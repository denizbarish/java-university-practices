package haftadort;

import java.util.Scanner;

public class TaksimetreProgrami {
    public static void main(String[] args) {
        Scanner al = new Scanner(System.in);
        double acilis = 50;
        double kmucret = 13.20;
        double km, taksimetre;
        System.out.print("Gidilen kilometre giriniz: ");
        km = al.nextDouble();
        taksimetre = (km * kmucret) + acilis;
        if(taksimetre < 100) taksimetre = 100;
        System.out.print("Taksimetre: " + taksimetre + " TL");
    }
}
