package haftadort;
import java.util.Scanner;
public class AyNumarasinaGoreMevsim {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ay numarasını girin (1-12): ");
        int ay = scanner.nextInt();

        String mevsim;

        switch (ay) {
            case 12:
            case 1:
            case 2:
                mevsim = "Kış";
                break;
            case 3:
            case 4:
            case 5:
                mevsim = "İlkbahar";
                break;
            case 6:
            case 7:
            case 8:
                mevsim = "Yaz";
                break;
            case 9:
            case 10:
            case 11:
                mevsim = "Sonbahar";
                break;
            default:
                mevsim = "Geçersiz ay numarası.";
        }

        System.out.println("Mevsim: " + mevsim);
        scanner.close();
    }
}
