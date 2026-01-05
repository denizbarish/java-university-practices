package haftaonuc;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KullaniciAdiSifreDogrulama {
    public static void main(String[] args) {
        JFrame loginFrame = new JFrame("Giriş");
        loginFrame.setSize(300, 200);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(new GridLayout(3, 2, 10, 10));

        JLabel userLabel = new JLabel("Kullanıcı:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Şifre:");
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Giriş");

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (username.equals("admin") && password.equals("1234")) {
                    JFrame mainFrame = new JFrame("Ana Ekran");
                    mainFrame.setSize(400, 300);
                    mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    mainFrame.setLayout(new FlowLayout());

                    mainFrame.add(new JLabel("Hoşgeldiniz " + username));
                    mainFrame.setVisible(true);

                    loginFrame.dispose();
                } else {
                    JOptionPane.showMessageDialog(
                            loginFrame,
                            "Hatalı kullanıcı adı veya şifre!"
                    );
                }
            }
        });

        loginFrame.add(userLabel);
        loginFrame.add(userField);
        loginFrame.add(passLabel);
        loginFrame.add(passField);
        loginFrame.add(new JLabel());
        loginFrame.add(loginButton);

        loginFrame.setVisible(true);
    }
}
