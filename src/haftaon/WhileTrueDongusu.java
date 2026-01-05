package haftaon;

import java.util.Scanner;

public class WhileTrueDongusu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while(true) {
            System.out.println("1. Selam ver");
            System.out.println("2. Çıkış");
            System.out.print("Seçim: ");
            int secim = input.nextInt();

            if(secim == 1) System.out.println("Merhaba!");
            else if(secim == 2) break;
            else System.out.println("Hatalı");
        }
    }
}
