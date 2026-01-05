package haftaonbir;

class Ogrenci {
    String ad;
    int yas;

    void bilgiGoster() {
        System.out.println("Ad: " + ad + ", Yaş: " + yas);
    }
}

public class NesneSinifUygulamalari {
    public static void main(String[] args) {
        Ogrenci ogr1 = new Ogrenci();
        ogr1.ad = "Ahmet";
        ogr1.yas = 20;
        ogr1.bilgiGoster();
    }
}
