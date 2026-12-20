import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Main {
    private JTextArea textArea;
    private File currentFile;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Текстовый редактор");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        textArea = new JTextArea();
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

    private void openFile(JFrame parent) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            try {
                textArea.setText(FileManager.readFile(currentFile));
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
}