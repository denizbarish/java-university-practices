package haftaonbir;

public class MetodHesapMakinesi {

    public static double hesap(double a, double b, char islem) {
        switch (islem) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b != 0 ? a / b : Double.NaN;
            default: return Double.NaN;
        }
    }

    public static void main(String[] args) {
        System.out.println(hesap(10, 5, '+'));
        System.out.println(hesap(10, 5, '*'));
    }
}
