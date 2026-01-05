package haftaoniki;

import javax.swing.*;

public class SifreAlaniEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Şifre Alanı");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(50, 30, 150, 30);
        frame.add(passwordField);

        JButton button = new JButton("Giriş");
        button.setBounds(50, 80, 100, 30);
        button.addActionListener(e -> {
            char[] sifre = passwordField.getPassword();
            JOptionPane.showMessageDialog(frame, "Şifre girildi");
        });
        frame.add(button);

        frame.setVisible(true);
    }
}
