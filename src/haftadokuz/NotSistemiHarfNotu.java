package haftadokuz;

import java.util.Scanner;

public class NotSistemiHarfNotu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Not (0-100): ");
        int not = input.nextInt();
        char harf;
        if(not >= 90) harf = 'A';
        else if(not >= 80) harf = 'B';
        else if(not >= 70) harf = 'C';
        else if(not >= 60) harf = 'D';
        else harf = 'F';
        System.out.println("Harf notu: " + harf);
    }
}
