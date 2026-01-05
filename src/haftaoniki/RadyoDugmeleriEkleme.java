package haftaoniki;

import javax.swing.*;

public class RadyoDugmeleriEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Radyo Düğmeleri");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JRadioButton radio1 = new JRadioButton("Erkek");
        radio1.setBounds(50, 30, 100, 30);
        frame.add(radio1);

        JRadioButton radio2 = new JRadioButton("Kadın");
        radio2.setBounds(50, 60, 100, 30);
        frame.add(radio2);

        ButtonGroup group = new ButtonGroup();
        group.add(radio1);
        group.add(radio2);

        JButton button = new JButton("Göster");
        button.setBounds(50, 100, 100, 30);
        button.addActionListener(e -> {
            String secim =
                    radio1.isSelected() ? "Erkek" :
                            radio2.isSelected() ? "Kadın" :
                                    "Seçim yok";
            JOptionPane.showMessageDialog(frame, secim);
        });
        frame.add(button);

        frame.setVisible(true);
    }
}
