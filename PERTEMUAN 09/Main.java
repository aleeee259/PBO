import java.util.Scanner;

public class Main {

    // PERTEMUAN 2: DATA TYPE, METHOD, VARIABLE, EXPRESSION
    public static double hitungTotal(int jumlah, double harga) {
        double total = jumlah * harga;
        return total;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // PERTEMUAN 6 & 7: Membuat objek pencatat transaksi & manajemen memori
        PencatatTransaksi rekap = new PencatatTransaksi();

        // VARIABLE DAN DATA TYPE
        String nama;
        int pilihan;
        int jumlah;
        double total;
        boolean jalan = true;

        System.out.println("====================================");
        System.out.println(" SISTEM PENGELOLAAN PESANAN BUKET");
        System.out.println("====================================");

        // MENU UTAMA DI DALAM MAIN
        while (jalan) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Pesan Buket (Hierarchical Inheritance)");
            System.out.println("2. Lihat Rekapitulasi Akhir");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("\nPILIH JENIS BUKET");
                    System.out.println("1. Buket Uang  - (Nominal Kustom)");
                    System.out.println("2. Buket Bunga - Rp75000");
                    System.out.println("3. Buket Snack - Rp50000");
                    System.out.print("Masukkan pilihan (1-3): ");

                    pilihan = input.nextInt();
                    input.nextLine();

                    // HIERARCHICAL INHERITANCE + ENCAPSULATION
                    Buket buket;

                    if (pilihan == 1) {
                        System.out.print("Masukkan nominal uang per buket (Contoh: 150000): Rp");
                        double nominalUang = input.nextDouble();
                        input.nextLine();

                        buket = new BuketUang(nominalUang);
                    } else if (pilihan == 2) {
                        buket = new BuketBunga(75000);
                    } else if (pilihan == 3) {
                        buket = new BuketSnack(50000);
                    } else {
                        System.out.println("Pilihan tidak valid!");
                        break;
                    }

                    System.out.print("Masukkan nama pemesan: ");
                    nama = input.nextLine();

                    System.out.print("Masukkan jumlah buket: ");
                    jumlah = input.nextInt();
                    input.nextLine();

                    if (jumlah <= 0) {
                        System.out.println("Jumlah pesanan harus lebih dari 0.");
                        break;
                    }

                    // PERTEMUAN 4: FUNCTION AND PARAMETER
                    total = hitungTotal(jumlah, buket.getHarga());

                    // Menampilkan struk pesanan per transaksi
                    System.out.println("\n========== STRUK PESANAN ==========");
                    System.out.println("Nama Pemesan : " + nama);
                    System.out.println("Jenis Buket  : " + buket.getJenisBuket());
                    System.out.println("Harga Satuan : Rp" + buket.getHarga());
                    System.out.println("Jumlah Buket : " + jumlah);
                    System.out.println("Total Bayar  : Rp" + total);
                    System.out.println("===================================");

                    // Simpan ke rekapitulasi (Pertemuan 6)
                    String detailTransaksi = nama + " - " + buket.getJenisBuket() + " (" + jumlah + " pcs) : Rp" + total;
                    rekap.tambahTransaksi(detailTransaksi, total);

                    // PERTEMUAN 7: MEMORY MANAGEMENT (Pembersihan referensi objek sementara)
                    buket = null;
                    break;

                case 2:
                    rekap.cetakRekapAkhir();
                    break;

                case 0:
                    jalan = false;
                    System.out.println("\nTerima kasih telah memesan buket!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
                    break;
            }
        }

        input.close();

        // PERTEMUAN 7: MEMORY MANAGEMENT (Garbage Collection hint)
        System.gc();
    }
}