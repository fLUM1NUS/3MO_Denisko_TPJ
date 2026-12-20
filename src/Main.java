import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.Position;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    private static final int MAX_WORD_LENGTH = 64;

    private JTextArea textArea;
    private File currentFile;

    private final ExecutorService autoCorrectExecutor = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "autocorrect-worker");
        thread.setDaemon(true);
        return thread;
    });

    private boolean applyingAutoCorrect = false;
    private int documentEpoch = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Текстовый редактор");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 400);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                autoCorrectExecutor.shutdownNow();
            }
        });

        textArea = new JTextArea();
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                scheduleSpellCheck(e);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {}

            @Override
            public void changedUpdate(DocumentEvent e) {}
        });
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem openItem = new JMenuItem("Открыть");
        JMenuItem saveItem = new JMenuItem("Сохранить");

        openItem.addActionListener(e -> openFile(frame));
        saveItem.addActionListener(e -> saveFile(frame));

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);

        frame.setVisible(true);
    }

    private void scheduleSpellCheck(DocumentEvent e) {
        if (applyingAutoCorrect || e.getLength() != 1) {
            return;
        }

        Document doc = e.getDocument();
        int offset = e.getOffset();

        try {
            char inserted = doc.getText(offset, 1).charAt(0);
            if (!isDelimiter(inserted) || offset == 0) {
                return;
            }

            int windowStart = Math.max(0, offset - MAX_WORD_LENGTH);
            String before = doc.getText(windowStart, offset - windowStart);

            int wordEndInSlice = before.length();
            int wordStartInSlice = wordEndInSlice;
            while (wordStartInSlice > 0 && isWordChar(before.charAt(wordStartInSlice - 1))) {
                wordStartInSlice--;
            }
            if (wordStartInSlice == wordEndInSlice) {
                return;
            }

            int wordStart = windowStart + wordStartInSlice;
            int wordEnd = windowStart + wordEndInSlice;

            if (wordStart == windowStart && windowStart > 0
                    && isWordChar(doc.getText(windowStart - 1, 1).charAt(0))) {
                return;
            }

            String word = before.substring(wordStartInSlice, wordEndInSlice);
            Position startPos = doc.createPosition(wordStart);
            Position endPos = doc.createPosition(wordEnd);
            int epoch = documentEpoch;

            if (!autoCorrectExecutor.isShutdown()) {
                autoCorrectExecutor.execute(() -> {
                    String corrected = AutoCorrector.correct(word);
                    if (!corrected.equals(word)) {
                        SwingUtilities.invokeLater(
                                () -> applyReplacement(doc, startPos, endPos, word, corrected, epoch)
                        );
                    }
                });
            }
        } catch (BadLocationException ignored) {
        }
    }

    private void applyReplacement(Document doc,
                                  Position startPos,
                                  Position endPos,
                                  String original,
                                  String replacement,
                                  int epoch) {
        if (epoch != documentEpoch || !(doc instanceof AbstractDocument)) {
            return;
        }

        int start = startPos.getOffset();
        int end = endPos.getOffset();
        int len = original.length();

        if (end - start != len || end > doc.getLength()) {
            return;
        }

        try {
            if (!doc.getText(start, len).equals(original)) {
                return;
            }
            if (start > 0 && isWordChar(doc.getText(start - 1, 1).charAt(0))) {
                return;
            }
            if (end < doc.getLength() && isWordChar(doc.getText(end, 1).charAt(0))) {
                return;
            }

            applyingAutoCorrect = true;
            try {
                ((AbstractDocument) doc).replace(start, len, replacement, null);
            } finally {
                applyingAutoCorrect = false;
            }
        } catch (BadLocationException ignored) {
        }
    }

    private void openFile(JFrame parent) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            try {
                String content = FileManager.readFile(currentFile);
                documentEpoch++;
                applyingAutoCorrect = true;
                try {
                    textArea.setText(content);
                } finally {
                    applyingAutoCorrect = false;
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(parent, "Ошибка чтения файла", "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveFile(JFrame parent) {
        if (currentFile == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;
            currentFile = chooser.getSelectedFile();
        }
        try {
            FileManager.saveFile(currentFile, textArea.getText());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(parent, "Ошибка сохранения", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static boolean isDelimiter(char ch) {
        return Character.isWhitespace(ch) || ".,!?;:)\"»".indexOf(ch) >= 0;
    }

    private static boolean isWordChar(char ch) {
        return Character.isLetter(ch) || ch == '-';
    }
}