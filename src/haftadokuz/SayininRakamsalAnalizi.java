package haftadokuz;

import java.util.Scanner;

public class SayininRakamsalAnalizi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sayı: ");
        String sayi = input.nextLine();
        int cift = 0;
        int tek = 0;
        for(int i=0; i<sayi.length(); i++) {
            int rakam = Character.getNumericValue(sayi.charAt(i));
            if(rakam % 2 == 0) cift++;
            else tek++;
        }
        System.out.println("Çift: " + cift);
        System.out.println("Tek: " + tek);
    }
}
