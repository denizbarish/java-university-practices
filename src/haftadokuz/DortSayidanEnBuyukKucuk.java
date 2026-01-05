package haftadokuz;

import java.util.Scanner;

public class DortSayidanEnBuyukKucuk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] sayilar = new int[4];
        for(int i=0; i<4; i++) {
            System.out.print("Sayı " + (i+1) + ": ");
            sayilar[i] = input.nextInt();
        }
        int enBuyuk = sayilar[0];
        int enKucuk = sayilar[0];
        for(int i=1; i<4; i++) {
            if(sayilar[i] > enBuyuk) enBuyuk = sayilar[i];
            if(sayilar[i] < enKucuk) enKucuk = sayilar[i];
        }
        System.out.println("En büyük: " + enBuyuk);
        System.out.println("En küçük: " + enKucuk);
    }
}

