package haftaon;

import java.util.Scanner;

public class ScannerKarsilastirma {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Sayı 1: ");
        double s1 = input.nextDouble();

        System.out.print("Sayı 2: ");
        double s2 = input.nextDouble();

        System.out.println("Eşit mi: " + (s1 == s2));
        System.out.println("Büyük mü: " + (s1 > s2));
    }
}
