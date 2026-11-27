import java.util.Scanner;

public class PenentuanHari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kode hari (0-6): ");
        int kodeHari = input.nextInt();

        if (kodeHari == 0) {
            System.out.println("Kode 0: Hari Minggu");
        } else if (kodeHari == 1) {
            System.out.println("Kode 1: Hari Senin");
        } else if (kodeHari == 2) {
            System.out.println("Kode 2: Hari Selasa");
        } else if (kodeHari == 3) {
            System.out.println("Kode 3: Hari Rabu");
        } else if (kodeHari == 4) {
            System.out.println("Kode 4: Hari Kamis");
        } else if (kodeHari == 5) {
            System.out.println("Kode 5: Hari Jumat");
        } else if (kodeHari == 6) {
            System.out.println("Kode 6: Hari Sabtu");
        } else {
            System.out.println("Kode yang Anda masukkan tidak valid! (Gunakan angka 0-6)");
        }
    }
}