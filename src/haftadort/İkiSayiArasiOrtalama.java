package haftadort;

import java.util.Scanner;

public class İkiSayiArasiOrtalama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("İlk sayı: ");
        double a = input.nextDouble();
        System.out.print("İkinci sayı: ");
        double b = input.nextDouble();
        double ortalama = (a + b) / 2;
        System.out.println("Ortalama: " + ortalama);
    }
}
