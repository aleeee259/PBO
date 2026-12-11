import java.util.Scanner;

public class HitungDiskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total pembelian (Rp): ");
        double totalPembelian = input.nextDouble();

        double diskon = 0;
        double totalBayar;

        if (totalPembelian >= 100000) {
            diskon = 0.10 * totalPembelian; // Diskon 10%
            System.out.println("Selamat! Anda mendapatkan diskon 10%.");
        } else {
            System.out.println("Maaf, Anda belum mendapatkan diskon.");
        }

        totalBayar = totalPembelian - diskon;

        System.out.println("Jumlah Diskon : Rp " + diskon);
        System.out.println("Total Bayar   : Rp " + totalBayar);
    }
}