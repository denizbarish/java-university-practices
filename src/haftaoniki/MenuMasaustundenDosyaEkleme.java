package haftaoniki;

import javax.swing.*;
import java.io.File;

public class MenuMasaustundenDosyaEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Menü ile Dosya");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu dosyaMenu = new JMenu("Dosya");
        JMenuItem dosyaAcItem = new JMenuItem("Dosya Aç");

        dosyaAcItem.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(frame);

            if (result == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                JOptionPane.showMessageDialog(
                        frame,
                        "Seçilen dosya: " + file.getName()
                );
            }
        });

        dosyaMenu.add(dosyaAcItem);
        menuBar.add(dosyaMenu);
        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
    }
}
