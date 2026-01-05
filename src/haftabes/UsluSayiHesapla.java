package haftabes;

import java.util.Scanner;

public class UsluSayiHesapla {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Taban: ");
        int taban = input.nextInt();
        System.out.print("Üs: ");
        int us = input.nextInt();
        int sonuc = 1;
        for(int i=0; i<us; i++) sonuc *= taban;
        System.out.println("Sonuç: " + sonuc);
    }
}
