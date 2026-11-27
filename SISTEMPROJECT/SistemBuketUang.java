import java.util.Scanner;

public class SistemBuketUang {

    // Pertemuan 4: Method/Fungsi dengan Parameter & Return Value
    // Menghitung total nilai uang lembaran yang dimasukkan ke dalam buket
    public static double hitungTotalUang(int nominal, int jumlahLembar) {
        return (double) nominal * jumlahLembar; // Pertemuan 2: Ekspresi Matematika & Type Casting
    }

    // Pertemuan 4: Method untuk menentukan biaya jasa pembuatan buket
    public static double hitungBiayaJasa(String jenisBuket) {
        // Pertemuan 3: Control Statement (Switch Case)
        switch (jenisBuket.toLowerCase()) {
            case "standard":
                return 30000.0;
            case "premium":
                return 60000.0;
            default:
                return 20000.0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pertemuan 2: Variable & Data Type
        String namaPemesan;
        int nominalUang, jumlahLembar;
        String jenisBuket;
        double totalUangBuket, biayaJasa, totalBayar;

        System.out.println("=== SISTEM PENGELOLAAN PESANAN BUKET UANG ===");

        System.out.print("Masukkan Nama Pemesan: ");
        namaPemesan = scanner.nextLine();

        System.out.print("Nominal Uang Lembaran (misal: 50000 / 100000): Rp ");
        nominalUang = scanner.nextInt();

        System.out.print("Jumlah Lembar Uang: ");
        jumlahLembar = scanner.nextInt();
        scanner.nextLine(); // Membersihkan buffer scanner

        System.out.print("Pilih Jenis Buket (Standard / Premium / Simple): ");
        jenisBuket = scanner.nextLine();

        // Pertemuan 4 & 2: Pemanggilan Fungsi dan Ekspresi Perhitungan
        totalUangBuket = hitungTotalUang(nominalUang, jumlahLembar);
        biayaJasa = hitungBiayaJasa(jenisBuket);
        totalBayar = totalUangBuket + biayaJasa;

        // Pertemuan 3: Control Statement (If-Else) untuk Pemberian Bonus / Diskon
        double diskon = 0;
        if (totalBayar >= 500000) {
            diskon = 25000.0;
            System.out.println("\n[Selamat! Anda mendapatkan Diskon Rp 25.000 karena pesanan di atas Rp 500.000]");
        } else {
            System.out.println("\n[Info: Tambah isi buket hingga Rp 500.000 untuk dapatkan potongan harga]");
        }

        double totalFinal = totalBayar - diskon;

        // Pertemuan 3: Control Statement (Perulangan For) untuk Simulasi Proses Pembuatan
        System.out.println("\n--- Memproses Pesanan Buket ---");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Tahap " + i + ": Menyusun lembaran uang ke-" + i + "...");
        }

        // Output Ringkasan Pesanan
        System.out.println("\n==================================");
        System.out.println("      RINGKASAN PESANAN BUKET      ");
        System.out.println("==================================");
        System.out.println("Pemesan         : " + namaPemesan);
        System.out.println("Total Uang Buket: Rp " + totalUangBuket);
        System.out.println("Biaya Jasa      : Rp " + biayaJasa);
        System.out.println("Potongan Diskon : Rp " + diskon);
        System.out.println("----------------------------------");
        System.out.println("TOTAL PEMBAYARAN: Rp " + totalFinal);
        System.out.println("==================================");

        scanner.close();
    }
}