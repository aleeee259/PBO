
import java.util.Scanner;

public class SistemPengelolaanBuket {

    // PERTEMUAN 2: DATA TYPE, METHOD, VARIABLE, EXPRESSION

    // METHOD untuk menghitung total harga pesanan
    public static double hitungTotal(int jumlah, double harga) {
        double total = jumlah * harga;
        return total;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // VARIABLE DAN DATA TYPE
        String nama;
        int pilihan;
        int jumlah;
        double total;
        boolean pesanLagi = true;

        System.out.println("====================================");
        System.out.println(" SISTEM PENGELOLAAN PESANAN BUKET");
        System.out.println("====================================");

        // PERTEMUAN 3: CONTROL STATEMENT
        // Perulangan untuk menerima pesanan berikutnya
        while (pesanLagi) {

            System.out.println("\nPILIH JENIS BUKET");
            System.out.println("1. Buket Uang  - Rp100000");
            System.out.println("2. Buket Bunga - Rp75000");
            System.out.println("3. Buket Snack - Rp50000");
            System.out.print("Masukkan pilihan (1-3): ");

            pilihan = input.nextInt();
            input.nextLine();

            // Memilih jenis buket menggunakan IF-ELSE
            // PERTEMUAN 5: ENCAPSULATION (CONCEPT)
            Buket buket;

            if (pilihan == 1) {
                buket = new Buket("Buket Uang", 100000);
            } else if (pilihan == 2) {
                buket = new Buket("Buket Bunga", 75000);
            } else if (pilihan == 3) {
                buket = new Buket("Buket Snack", 50000);
            } else {
                System.out.println("Pilihan tidak valid!");
                continue;
            }

            System.out.print("Masukkan nama pemesan: ");
            nama = input.nextLine();

            System.out.print("Masukkan jumlah buket: ");
            jumlah = input.nextInt();
            input.nextLine();

            // Memastikan jumlah pesanan lebih dari nol
            if (jumlah <= 0) {
                System.out.println(
                    "Jumlah pesanan harus lebih dari 0."
                );
                continue;
            }

            // PERTEMUAN 4: FUNCTION AND PARAMETER
            // Memanggil method dengan dua argumen
            total = hitungTotal(jumlah, buket.getHarga());

            // Menampilkan struk pesanan
            System.out.println("\n========== STRUK PESANAN ==========");
            System.out.println("Nama Pemesan : " + nama);
            System.out.println(
                "Jenis Buket  : " + buket.getJenisBuket()
            );
            System.out.println(
                "Harga Satuan : Rp" + buket.getHarga()
            );
            System.out.println("Jumlah Buket : " + jumlah);
            System.out.println("Total Bayar  : Rp" + total);
            System.out.println("===================================");

            // Menanyakan apakah ingin memesan lagi
            System.out.print("Apakah ingin memesan lagi? (y/t): ");
            String jawaban = input.nextLine();

            if (jawaban.equalsIgnoreCase("t")) {
                pesanLagi = false;
            }
        }

        System.out.println(
            "\nTerima kasih telah memesan buket!"
        );

        input.close();
    }
}

// PERTEMUAN 5: ENCAPSULATION (CONCEPT)
// Class Buket untuk melindungi data jenis buket dan harga
class Buket {

    // Atribut dibuat private agar tidak diakses langsung
    private String jenisBuket;
    private double harga;

    // Constructor untuk mengisi data awal
    public Buket(String jenisBuket, double harga) {
        this.jenisBuket = jenisBuket;
        setHarga(harga);
    }

    // Getter untuk mengambil jenis buket
    public String getJenisBuket() {
        return jenisBuket;
    }

    // Setter untuk mengubah jenis buket
    public void setJenisBuket(String jenisBuket) {
        this.jenisBuket = jenisBuket;
    }

    // Getter untuk mengambil harga
    public double getHarga() {
        return harga;
    }

    // Setter untuk mengubah harga dengan validasi
    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        }
    }
}
