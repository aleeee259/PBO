import java.util.Scanner;
public class BuketUang {
   
    // FUNCTION & PARAMETER
    // Function ini menerima 3 parameter (lembar, nominal, jasa) 
    // dan mengembalikan nilai total bayar (return double).
    public static double hitungTotal(int lembar, double nominal, double jasa) {
        
        // EXPRESSION & OPERATION
        // Operasi perkalian untuk menghitung total nominal uang kertas
        double totalUang = lembar * nominal; 
        double diskon = 0;

        // CONTROL STATEMENT (SELECTION / IF-ELSE)
        // Percabangan untuk menentukan diskon berdasarkan jumlah lembar
        if (lembar >= 20) {
            diskon = 10000; // Diskon Rp 10.000 jika lembar >= 20
        } else if (lembar >= 10) {
            diskon = 5000;  // Diskon Rp 5.000 jika lembar >= 10
        }

        // Return ekspresi matematika akhir (Total Uang + Biaya Jasa - Diskon)
        return totalUang + jasa - diskon;
    }
    // MAIN METHOD: Program utama dijalankan dari sini
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari keyboard
        Scanner input = new Scanner(System.in);

        // VARIABLE & DATA TYPE
        // Deklarasi variabel dengan tipe data double
        double biayaJasa = 30000;

        System.out.println("=== SISTEM PENGELOLAAN PESANAN BUKET UANG ===");
        System.out.print("Masukkan jumlah pesanan: ");
        int jumlahPesanan = input.nextInt();

        // CONTROL STATEMENT (LOOPING / FOR)
        // Pengulangan untuk memproses input pesanan sebanyak 'jumlahPesanan'
        for (int i = 1; i <= jumlahPesanan; i++) {
            System.out.println("\n--- Input Pesanan Ke-" + i + " ---");
            
            System.out.print("Nama Pemesan : ");
            // Menggunakan input.next() untuk membaca 1 kata nama pemesan
            String nama = input.next(); 

            System.out.print("Jumlah Lembar: ");
            // Variable tipe data int
            int lembar = input.nextInt(); 

            System.out.print("Nominal/Lbr  : ");
            // Variable tipe data double
            double nominal = input.nextDouble();

            // PEMANGGILAN FUNCTION DENGAN PARAMETER
            // Mengirimkan argumen lembar, nominal, dan biayaJasa ke function hitungTotal
            double totalBayar = hitungTotal(lembar, nominal, biayaJasa);

            // Menampilkan output hasil perhitungan
            System.out.println("\n[HASIL STRUK PESANAN KE-" + i + "]");
            System.out.println("Nama Pemesan : " + nama);
            System.out.println("Total Bayar  : Rp " + totalBayar);
        }

        // Membuka/menutup scanner setelah selesai
        input.close();
    }
}