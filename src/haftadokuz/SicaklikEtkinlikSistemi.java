package haftadokuz;

import java.util.Scanner;

public class SicaklikEtkinlikSistemi {
    public static void main(String[] args) {
        Scanner al = new Scanner(System.in);
        double sicaklik;
        String oneri;

        System.out.print("Hava sıcaklığını giriniz: ");
        sicaklik = al.nextDouble();

        if(sicaklik < 5){
            oneri = "Kayak";
        } else if(sicaklik > 5 && sicaklik < 15) {
            oneri = "Sinema";
        } else if(sicaklik > 15 && sicaklik < 25) {
            oneri = "Piknik";
        } else {
            oneri = "Yüzme";
        }
        System.out.print("Hava sıcaklığı: " + sicaklik + " C");
        System.out.print("\n");
        System.out.print("Önerilen Etkinlik: " + oneri);
    }
}
