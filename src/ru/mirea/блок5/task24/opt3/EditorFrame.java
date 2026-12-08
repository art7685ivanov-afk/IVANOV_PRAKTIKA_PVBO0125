package ru.mirea.блок5.task24.opt3;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Font;

public class EditorFrame extends JFrame {
    private final ICreateDocument factory;
    private IDocument document;

    private final JLabel titleLabel = new JLabel(" ", SwingConstants.CENTER);
    private final JTextArea contentArea = new JTextArea();
    private final JMenuItem saveItem = new JMenuItem("Save");

    public EditorFrame(ICreateDocument factory) {
        super("Редактор");
        this.factory = factory;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setJMenuBar(createMenuBar());

        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);

        add(titleLabel, BorderLayout.NORTH);
        add(new JScrollPane(contentArea), BorderLayout.CENTER);

        setSize(600, 420);
        setLocationRelativeTo(null);
        updateView();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem exitItem = new JMenuItem("Exit");

        newItem.addActionListener(e -> newDocument());
        openItem.addActionListener(e -> openDocument());
        saveItem.addActionListener(e -> saveDocument());
        exitItem.addActionListener(e -> dispose());

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        return menuBar;
    }

    public void newDocument() {
        replaceDocument(factory.createNew());
        contentArea.setText("");
        titleLabel.setText(document.getType() + ": новый документ");
    }

    public void openDocument() {
        String name = JOptionPane.showInputDialog(this, "Имя файла:", "document.txt");
        if (name != null && !name.isBlank()) {
            openDocument(name.trim());
        }
    }

    public void openDocument(String name) {
        try {
            replaceDocument(factory.createOpen(name));
            contentArea.setText("");
            titleLabel.setText(document.getType() + ": " + document.getName());
        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void saveDocument() {
        if (document == null) {
            JOptionPane.showMessageDialog(this, "Нет открытого документа",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            document.save();
            titleLabel.setText(document.getType() + ": " + document.getName());
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public IDocument getDocument() {
        return document;
    }

    private void replaceDocument(IDocument newDocument) {
        if (document != null) {
            document.close();
        }
        document = newDocument;
        updateView();
    }

    private void updateView() {
        saveItem.setEnabled(document != null && document.getName() != null
                && !"Без имени".equals(document.getName()));
    }
}
