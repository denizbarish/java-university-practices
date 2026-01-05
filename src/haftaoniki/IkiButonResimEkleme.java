package haftaoniki;

import javax.swing.*;
import java.awt.*;

public class IkiButonResimEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Resim Ekleme");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        ImageIcon resim = new ImageIcon("resim.jpg");
        JLabel label = new JLabel(resim);

        JButton buton1 = new JButton("Göster");
        JButton buton2 = new JButton("Gizle");

        buton1.addActionListener(e -> {
            frame.add(label);
            frame.revalidate();
            frame.repaint();
        });

        buton2.addActionListener(e -> {
            frame.remove(label);
            frame.revalidate();
            frame.repaint();
        });

        frame.add(buton1);
        frame.add(buton2);
        frame.setVisible(true);
    }
}
