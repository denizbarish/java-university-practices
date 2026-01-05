package haftaon;

import java.util.Scanner;

public class TernaryPozitifNegatif {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Sayı: ");
        int sayi = input.nextInt();

        String durum = (sayi > 0) ? "Pozitif"
                : (sayi < 0) ? "Negatif"
                : "Sıfır";

        System.out.println(durum);
    }
}
