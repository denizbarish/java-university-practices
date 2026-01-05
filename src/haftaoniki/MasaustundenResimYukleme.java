package haftaoniki;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;

public class MasaustundenResimYukleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Masaüstünden Resim");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel label = new JLabel();
        JButton button = new JButton("Resim Yükle");

        button.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileFilter(
                    new FileNameExtensionFilter("Resimler", "jpg", "png", "gif")
            );

            int result = fileChooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                ImageIcon resim = new ImageIcon(file.getAbsolutePath());
                label.setIcon(resim);
            }
        });

        frame.add(button, BorderLayout.NORTH);
        frame.add(label, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
