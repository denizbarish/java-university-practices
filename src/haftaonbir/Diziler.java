package haftaonbir;

import java.util.Random;

public class Diziler {
    public static void main(String[] args) {
        int[] dizi1 = new int[5];
        int[] dizi2 = {1, 2, 3, 4, 5};

        dizi1[0] = 10;
        dizi1[1] = 20;
        System.out.println("Dizi uzunluğu: " + dizi1.length);

        for(int i=0; i<dizi1.length; i++) {
            System.out.println("Eleman " + i + ": " + dizi1[i]);
        }

        for(int eleman : dizi2) {
            System.out.println("Foreach: " + eleman);
        }

        int[][] cokBoyutlu = {{1,2,3}, {4,5,6}};

        Random rand = new Random();
        int[] notlar = new int[10];
        for(int i=0; i<notlar.length; i++) {
            notlar[i] = rand.nextInt(101);
        }

        int toplam = 0;
        for(int not : notlar) toplam += not;
        System.out.println("Not ortalaması: " + (toplam / 10.0));
    }
}
