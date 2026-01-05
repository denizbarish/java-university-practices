package haftaoniki;

import javax.swing.*;

public class MerhabaDunyaYazdirma {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Merhaba");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Merhaba Dünya!");
        label.setBounds(50, 50, 200, 30);
        frame.add(label);

        frame.setLayout(null);
        frame.setVisible(true);
    }
}
