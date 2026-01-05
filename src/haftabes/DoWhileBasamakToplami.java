package haftabes;

import java.util.Scanner;

public class DoWhileBasamakToplami {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sayı: ");
        int sayi = input.nextInt();
        int toplam = 0;
        do {
            toplam += sayi % 10;
            sayi /= 10;
        } while(sayi > 0);
        System.out.println("Basamak toplamı: " + toplam);
    }
}
