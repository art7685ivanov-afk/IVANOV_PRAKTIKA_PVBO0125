package ru.mirea.блок5.task24.opt3;

import javax.swing.SwingUtilities;

public class Task24_3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EditorFrame frame = new EditorFrame(new CreateTextDocument());
            frame.setVisible(true);
        });
    }
}
