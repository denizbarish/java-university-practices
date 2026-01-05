package haftadort;

import java.util.Scanner;

public class UcakBiletFiyat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Mesafe (km): ");
        int mesafe = input.nextInt();
        System.out.print("Yaş: ");
        int yas = input.nextInt();
        System.out.print("Tip (1: Tek, 2: Gidiş-Dönüş): ");
        int tip = input.nextInt();

        double fiyat = mesafe * 0.10;
        if(yas < 12) fiyat *= 0.5;
        else if(yas <= 24) fiyat *= 0.9;
        else if(yas > 65) fiyat *= 0.7;
        if(tip == 2) fiyat *= 1.6;
        System.out.println("Fiyat: " + fiyat);
    }
}
