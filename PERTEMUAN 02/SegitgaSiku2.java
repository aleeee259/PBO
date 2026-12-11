import java.util.Scanner;

public class SegitgaSiku2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double alas, tinggi, luas;

        System.out.print("Masukkan alas: ");
        alas = input.nextDouble();

        System.out.print("Masukkan tinggi: ");
        tinggi = input.nextDouble();

        luas = 0.5 * alas * tinggi;

        System.out.println("Luas Segitiga Siku-Siku = " + luas);

        input.close();
    }
}