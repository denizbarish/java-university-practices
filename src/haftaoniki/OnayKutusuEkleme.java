package haftaoniki;

import javax.swing.*;

public class OnayKutusuEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Onay Kutusu");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JCheckBox check1 = new JCheckBox("Seçenek 1");
        check1.setBounds(50, 30, 100, 30);
        frame.add(check1);

        JCheckBox check2 = new JCheckBox("Seçenek 2");
        check2.setBounds(50, 60, 100, 30);
        frame.add(check2);

        JButton button = new JButton("Göster");
        button.setBounds(50, 100, 100, 30);
        button.addActionListener(e -> {
            String secilenler = "";
            if (check1.isSelected()) secilenler += "Seçenek 1 ";
            if (check2.isSelected()) secilenler += "Seçenek 2 ";
            JOptionPane.showMessageDialog(frame, secilenler);
        });
        frame.add(button);

        frame.setVisible(true);
    }
}
