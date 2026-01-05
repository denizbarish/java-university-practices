package haftaon;

import java.util.Scanner;

public class ScannerAveBSayisiAlma {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("A sayısı: ");
        int a = input.nextInt();

        System.out.print("B sayısı: ");
        int b = input.nextInt();

        System.out.println("A: " + a + ", B: " + b);
    }
}
