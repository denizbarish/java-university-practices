package haftadort;

import java.util.Arrays;
import java.util.Scanner;

public class SayilariSirala {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] sayilar = new int[3];

        for(int i=0; i<3; i++) {
            System.out.print("Sayı " + (i+1) + ": ");
            sayilar[i] = input.nextInt();
        }

        Arrays.sort(sayilar);
        System.out.println("Küçükten büyüğe: " + sayilar[0] + " " + sayilar[1] + " " + sayilar[2]);
        System.out.println("Büyükten küçüğe: " + sayilar[2] + " " + sayilar[1] + " " + sayilar[0]);
    }
}
