package haftaonbir;

public class MetodOrtalamaHesaplama {

    public static double ortalama(double[] sayilar) {
        double toplam = 0;

        for (double sayi : sayilar) {
            toplam += sayi;
        }

        return toplam / sayilar.length;
    }

    public static void main(String[] args) {
        double[] notlar = {85, 90, 78, 92, 88};
        System.out.println("Ortalama: " + ortalama(notlar));
    }
}
