package haftadort;

import java.util.Scanner;

public class VucutKitleIndeks {
    public static void main(String[] args) {
        Scanner al = new Scanner(System.in);
        double kilo, boy, bmi;
        String durum;

        System.out.print("Kilonuzu giriniz (kg): ");
        kilo = al.nextDouble();

        if(kilo < 1) {
            System.out.println("Kilonuz 0'dan büyük olmalıdır.");
            return;
        }

        System.out.print("Boyunuzu giriniz (m): ");
        boy = al.nextDouble();

        if(boy < 1) {
            System.out.println("Boyunuz 0'dan büyük olmalıdır.");
            return;
        }

        bmi = (kilo / boy*boy);

        if(bmi >= 18.5){
            durum = "Sağlıklı";
        } else if(bmi >= 25) {
            durum = "Şişman";
        } else if(bmi >= 30) {
            durum = "Obez";
        } else {
            durum = "Aşırı Obez";
        }
        System.out.print("Vücut kitle endeksiniz: " + bmi);
        System.out.print("\n");
        System.out.print("Durumunuz: " + durum);
    }
}
