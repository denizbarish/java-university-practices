package haftadokuz;

import java.util.Scanner;

public class SifreSifirlamaSimulasyonu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String sifre = "1234";

        System.out.print("Mevcut şifre: ");
        String girilen = input.nextLine();

        if(girilen.equals(sifre)) {
            System.out.print("Yeni şifre: ");
            sifre = input.nextLine();
            System.out.println("Şifre değiştirildi");
        } else {
            System.out.println("Hatalı şifre");
        }
    }
}
