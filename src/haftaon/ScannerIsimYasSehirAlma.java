package haftaon;

import java.util.Scanner;

public class ScannerIsimYasSehirAlma {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("İsim: ");
        String isim = input.nextLine();

        System.out.print("Yaş: ");
        int yas = input.nextInt();
        input.nextLine(); // boş satırı temizler

        System.out.print("Şehir: ");
        String sehir = input.nextLine();

        System.out.println(isim + ", " + yas + ", " + sehir);
    }
}
