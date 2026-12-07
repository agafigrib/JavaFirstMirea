package ru.mirea.task24;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;

interface IDocument {
    String content();
    Path path();
    void save(Path path, String content) throws IOException;
}

interface ICreateDocument {
    IDocument createNew();
    IDocument createOpen(Path path) throws IOException;
}

final class TextDocument implements IDocument {
    private Path path;
    private String content;

    TextDocument(Path path, String content) {
        this.path = path;
        this.content = content;
    }

    public Path path() { return path; }
    public String content() { return content; }

    public void save(Path path, String content) throws IOException {
        Files.writeString(path, content);
        this.path = path;
        this.content = content;
    }
}

final class CreateTextDocument implements ICreateDocument {
    public IDocument createNew() {
        return new TextDocument(null, "");
    }

    public IDocument createOpen(Path path) throws IOException {
        return new TextDocument(path, Files.readString(path));
    }
}

public class TextEditor extends JFrame {
    private final ICreateDocument factory;
    private final JTextArea area = new JTextArea(18, 55);
    private final JFileChooser files = new JFileChooser();
    private IDocument document;

    public TextEditor(ICreateDocument factory) {
        this.factory = factory;
        JMenu file = new JMenu("File");
        addItem(file, "New", () -> {
            if (canDiscard()) showDocument(factory.createNew());
        });
        addItem(file, "Open", this::open);
        addItem(file, "Save", this::save);
        addItem(file, "Exit", this::exit);
        JMenuBar menu = new JMenuBar();
        menu.add(file);
        setJMenuBar(menu);
        add(new JScrollPane(area), BorderLayout.CENTER);
        JLabel help = new JLabel("Напечатайте текст. File → Open открывает файл, File → Save сохраняет.");
        help.setBorder(BorderFactory.createEmptyBorder(5, 6, 5, 6));
        add(help, BorderLayout.SOUTH);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent event) { exit(); }
        });
        showDocument(factory.createNew());
        pack();
        setLocationRelativeTo(null);
    }

    private void addItem(JMenu menu, String title, Runnable action) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(event -> action.run());
        menu.add(item);
    }

    private void showDocument(IDocument next) {
        document = next;
        area.setText(document.content());
        area.setCaretPosition(0);
        updateTitle();
    }

    private void updateTitle() {
        setTitle(document.path() == null ? "Без имени" : document.path().getFileName().toString());
    }

    private boolean canDiscard() {
        return area.getText().equals(document.content())
                || JOptionPane.showConfirmDialog(this, "Закрыть без сохранения?",
                   "Несохранённые изменения", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private void open() {
        if (!canDiscard() || files.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            showDocument(factory.createOpen(files.getSelectedFile().toPath()));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void save() {
        Path path = document.path();
        if (path == null) {
            if (files.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
            path = files.getSelectedFile().toPath();
            if (Files.exists(path) && JOptionPane.showConfirmDialog(this, "Заменить файл?",
                    "Сохранение", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        }
        try {
            document.save(path, area.getText());
            updateTitle();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void exit() {
        if (canDiscard()) dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TextEditor(new CreateTextDocument()).setVisible(true));
    }
}
