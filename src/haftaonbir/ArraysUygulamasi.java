package haftaonbir;

import java.util.Arrays;

public class ArraysUygulamasi {
    public static void main(String[] args) {
        int[] dizi = {5, 2, 8, 1, 9};
        System.out.println("Dizi: " + Arrays.toString(dizi));

        int[] kopya = Arrays.copyOf(dizi, dizi.length);
        kopya[0] = 100;
        System.out.println("Değiştirilmiş: " + Arrays.toString(kopya));

        Arrays.sort(dizi);
        System.out.println("Sıralı: " + Arrays.toString(dizi));

        int index = Arrays.binarySearch(dizi, 8);
        System.out.println("8'in indexi: " + index);
    }
}
