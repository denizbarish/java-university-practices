package haftabes;

import java.util.Scanner;

public class KombinasyonHesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("n: ");
        int n = input.nextInt();
        System.out.print("r: ");
        int r = input.nextInt();
        long kombinasyon = faktoriyel(n) / (faktoriyel(r) * faktoriyel(n-r));
        System.out.println("Kombinasyon: " + kombinasyon);
    }
    public static long faktoriyel(int x) {
        long sonuc = 1;
        for(int i=1; i<=x; i++) sonuc *= i;
        return sonuc;
    }
}
