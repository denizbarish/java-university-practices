package haftauc;
import java.util.Scanner;
public class TernaryNotOrtalamasi {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double toplam = 0;

    for(int i=1; i<=5; i++) {
        System.out.print("Ders " + i + " notu: ");
        toplam += input.nextDouble();
    }

    double ortalama = toplam / 5;
    String durum = (ortalama >= 50) ? "Geçti" : "Kaldı";
    System.out.println("Ortalama: " + ortalama);
    System.out.println("Durum: " + durum);
}
}
