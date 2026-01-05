package haftaoniki;

import javax.swing.*;

public class AcilirListeEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Açılır Liste");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        String[] diller = {"Java", "Python", "C++", "JavaScript"};
        JComboBox<String> comboBox = new JComboBox<>(diller);
        comboBox.setBounds(50, 30, 150, 30);
        frame.add(comboBox);

        JButton button = new JButton("Göster");
        button.setBounds(50, 80, 100, 30);
        button.addActionListener(e -> {
            String secilen = (String) comboBox.getSelectedItem();
            JOptionPane.showMessageDialog(frame, "Seçilen: " + secilen);
        });
        frame.add(button);

        frame.setVisible(true);
    }
}


