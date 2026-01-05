package haftaon;

import java.util.Scanner;

public class GirilenDegereGoreMevsim {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ay adı: ");
        String ay = input.nextLine().toLowerCase();

        switch(ay) {
            case "aralık": case "ocak": case "şubat":
                System.out.println("Kış"); break;
            case "mart": case "nisan": case "mayıs":
                System.out.println("İlkbahar"); break;
            case "haziran": case "temmuz": case "ağustos":
                System.out.println("Yaz"); break;
            case "eylül": case "ekim": case "kasım":
                System.out.println("Sonbahar"); break;
            default:
                System.out.println("Geçersiz");
        }
    }
}

