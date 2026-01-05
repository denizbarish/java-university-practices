package haftaoniki;

import javax.swing.*;
import java.awt.*;

public class LayoutManagerHizalama {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Layout Manager");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel northPanel = new JPanel();
        northPanel.add(new JLabel("Üst Panel"));
        frame.add(northPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2));
        for (int i = 1; i <= 4; i++) {
            centerPanel.add(new JButton("Buton " + i));
        }
        frame.add(centerPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}

