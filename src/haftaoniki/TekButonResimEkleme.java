package haftaoniki;


import javax.swing.*;
import java.awt.*;

public class TekButonResimEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Tek Buton Resim");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        ImageIcon resim = new ImageIcon("resim.jpg");
        JLabel label = new JLabel();

        JButton button = new JButton("Resmi Göster");
        button.addActionListener(e -> label.setIcon(resim));

        frame.add(button, BorderLayout.NORTH);
        frame.add(label, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}

