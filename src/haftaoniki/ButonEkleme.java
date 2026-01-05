package haftaoniki;

import javax.swing.*;

public class ButonEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Buton");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JButton button = new JButton("Tıkla");
        button.setBounds(100, 50, 100, 40);
        button.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Butona tıklandı!")
        );
        frame.add(button);

        frame.setVisible(true);
    }
}
