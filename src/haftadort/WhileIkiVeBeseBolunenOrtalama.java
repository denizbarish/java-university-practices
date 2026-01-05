package haftadort;

import java.util.Scanner;

public class WhileIkiVeBeseBolunenOrtalama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Başlangıç: ");
        int bas = input.nextInt();
        System.out.print("Bitiş: ");
        int bit = input.nextInt();
        int toplam = 0;
        int sayac = 0;
        int i = bas;
        while(i <= bit) {
            if(i % 2 == 0 && i % 5 == 0) {
                toplam += i;
                sayac++;
            }
            i++;
        }
        if(sayac > 0) System.out.println("Ortalama: " + (toplam / (double)sayac));
        else System.out.println("Sayı yok");
    }
}
