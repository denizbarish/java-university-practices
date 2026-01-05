package haftaoniki;

import javax.swing.*;

public class MenuOlusturma {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Menü");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();

        JMenu dosyaMenu = new JMenu("Dosya");
        JMenu duzenMenu = new JMenu("Düzen");

        JMenuItem acItem = new JMenuItem("Aç");
        JMenuItem kaydetItem = new JMenuItem("Kaydet");
        JMenuItem cikisItem = new JMenuItem("Çıkış");

        dosyaMenu.add(acItem);
        dosyaMenu.add(kaydetItem);
        dosyaMenu.addSeparator();
        dosyaMenu.add(cikisItem);

        menuBar.add(dosyaMenu);
        menuBar.add(duzenMenu);

        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
    }
}

