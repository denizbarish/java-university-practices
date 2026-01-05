package haftadort;

import java.util.Scanner;

public class DikUcgenHipotenus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Birinci kenar: ");
        double a = input.nextDouble();
        System.out.print("İkinci kenar: ");
        double b = input.nextDouble();
        double c = Math.sqrt(a*a + b*b);
        System.out.println("Hipotenüs: " + c);
    }
}
