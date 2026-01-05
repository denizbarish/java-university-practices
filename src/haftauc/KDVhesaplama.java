package haftauc;
import java.util.Scanner;
public class KDVhesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen Tutar girin: ");
        double tutar = input.nextDouble();
        double kdv = tutar * 0.18;
        double kdvli_tutar = tutar + kdv;
        System.out.println("KDV: " + kdv);
        System.out.println("Toplam: " + kdvli_tutar);
    }
}
