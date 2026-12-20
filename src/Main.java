import org.w3c.dom.*;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.xml.parsers.DocumentBuilderFactory;
import java.awt.*;
import java.io.File;

public class Main {
    private JTree tree;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("XML Парсер (JTree)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);

        // Изначально дерево пустое с заглушкой
        tree = new JTree(new DefaultMutableTreeNode("Откройте XML-файл..."));
        frame.add(new JScrollPane(tree), BorderLayout.CENTER);

        // Верхняя панель с кнопкой открытия файла
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton openBtn = new JButton("Открыть XML");
        openBtn.addActionListener(e -> openXmlFile(frame));
        topPanel.add(openBtn);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.setVisible(true);
    }

    private void openXmlFile(JFrame parent) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("XML файлы (*.xml)", "xml"));

        if (chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                DefaultMutableTreeNode root = XmlTreeBuilder.parse(file);
                tree.setModel(new DefaultTreeModel(root));
                expandAllNodes(); // Автоматически раскрываем всё дерево
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        parent,
                        "Ошибка при чтении XML:\n" + ex.getMessage(),
                        "Ошибка",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // Метод для раскрытия всех веток дерева сразу после загрузки
    private void expandAllNodes() {
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }
    }

    // Парсер XML в узлы JTree
    private static class XmlTreeBuilder {
        public static DefaultMutableTreeNode parse(File file) throws Exception {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(file);
            doc.getDocumentElement().normalize();
            return buildNode(doc.getDocumentElement());
        }

        private static DefaultMutableTreeNode buildNode(Node xmlNode) {
            DefaultMutableTreeNode treeNode = new DefaultMutableTreeNode(xmlNode.getNodeName());

            NodeList children = xmlNode.getChildNodes();
            for (int i = 0; i < children.getLength(); i++) {
                Node child = children.item(i);

                if (child.getNodeType() == Node.ELEMENT_NODE) {
                    treeNode.add(buildNode(child));
                } else if (child.getNodeType() == Node.TEXT_NODE) {
                    String text = child.getTextContent().trim();
                    if (!text.isEmpty()) {
                        treeNode.add(new DefaultMutableTreeNode(text));
                    }
                }
            }
            return treeNode;
        }
    }
}