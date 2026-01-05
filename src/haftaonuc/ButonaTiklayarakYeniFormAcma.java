package haftaonuc;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ButonaTiklayarakYeniFormAcma {
    public static void main(String[] args) {
        JFrame frame1 = new JFrame("Ana Form");
        frame1.setSize(300, 200);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setLayout(null);

        JButton button = new JButton("Yeni Form Aç");
        button.setBounds(50, 50, 150, 40);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame frame2 = new JFrame("Yeni Form");
                frame2.setSize(250, 150);
                frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame2.setLayout(new FlowLayout());

                frame2.add(new JLabel("Bu yeni bir form!"));
                frame2.setVisible(true);
            }
        });

        frame1.add(button);
        frame1.setVisible(true);
    }
}
