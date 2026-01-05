package haftaoniki;

import javax.swing.*;

public class MetinKutusuEkleme {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Metin Kutusu");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JTextField textField = new JTextField();
        textField.setBounds(50, 30, 200, 30);
        frame.add(textField);

        JLabel label = new JLabel();
        label.setBounds(50, 80, 300, 30);
        frame.add(label);

        JButton button = new JButton("Göster");
        button.setBounds(260, 30, 100, 30);
        button.addActionListener(e ->
                label.setText("Metin: " + textField.getText())
        );
        frame.add(button);

        frame.setVisible(true);
    }
}
