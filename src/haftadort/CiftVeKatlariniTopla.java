package haftadort;

import java.util.Scanner;

public class CiftVeKatlariniTopla {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Limit: ");
        int limit = input.nextInt();
        int toplam = 0;
        for(int i=1; i<=limit; i++) {
            if(i % 2 == 0 && i % 7 == 0) toplam += i;
        }
        System.out.println("Toplam: " + toplam);
    }
}
