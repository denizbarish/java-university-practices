package haftaon;

import java.util.Scanner;

public class TernaryHesapMakinesi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Sayı 1: ");
        double a = input.nextDouble();

        System.out.print("Sayı 2: ");
        double b = input.nextDouble();

        System.out.print("İşlem (1:+ 2:- 3:* 4:/): ");
        int islem = input.nextInt();

        double sonuc =
                (islem == 1) ? a + b :
                        (islem == 2) ? a - b :
                                (islem == 3) ? a * b :
                                        (islem == 4) ? (b != 0 ? a / b : Double.NaN)
                                                : Double.NaN;

        System.out.println("Sonuç: " + sonuc);
    }
}
