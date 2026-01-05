package haftadort;
import java.util.Scanner;
public class ArtilYilHesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Yıl: ");
        int yil = input.nextInt();
        boolean artik = (yil % 4 == 0 && yil % 100 != 0) || (yil % 400 == 0);
        System.out.println(artik ? "Artık yıl" : "Artık yıl değil");
    }
}
