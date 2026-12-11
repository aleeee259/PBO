import java.util.Scanner;

public class Main {

    public static double hitungTotal(int jumlah, double hargaSatuan) {
        return jumlah * hargaSatuan;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PencatatTransaksi rekap = new PencatatTransaksi();

        String nama;
        int pilihan;
        int jumlah;
        double hargaSatuan;
        double total;
        boolean jalan = true;

        System.out.println("====================================");
        System.out.println(" SISTEM PENGELOLAAN PESANAN BUKET");
        System.out.println("====================================");

        while (jalan) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Pesan Buket");
            System.out.println("2. Lihat Rekapitulasi Akhir");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("\nPILIH JENIS BUKET");
                    System.out.println("1. Buket Uang  - Nominal Kustom");
                    System.out.println("2. Buket Bunga - Rp75000");
                    System.out.println("3. Buket Snack - Rp50000");
                    System.out.print("Masukkan pilihan (1-3): ");

                    pilihan = input.nextInt();
                    input.nextLine();

                    // Polymorphism: variabel bertipe superclass Buket menampung objek subclass
                    Buket buket;

                    if (pilihan == 1) {
                        System.out.print("Masukkan nominal uang per buket: Rp");
                        double nominalUang = input.nextDouble();
                        input.nextLine();

                        System.out.print("Masukkan biaya rangkai: Rp");
                        double biayaRangkai = input.nextDouble();
                        input.nextLine();

                        buket = new BuketUang(nominalUang, biayaRangkai);
                    } else if (pilihan == 2) {
                        System.out.print("Masukkan jenis bunga (contoh: Mawar): ");
                        String jenisBunga = input.nextLine();
                        buket = new BuketBunga(75000, jenisBunga);
                    } else if (pilihan == 3) {
                        System.out.print("Masukkan jumlah isi snack: ");
                        int isiSnack = input.nextInt();
                        input.nextLine();
                        buket = new BuketSnack(50000, isiSnack);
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

                    // Pemanggilan method yang di-override sesuai tipe objek aslinya
                    hargaSatuan = buket.hitungHargaSatuan(jumlah);
                    total = hitungTotal(jumlah, hargaSatuan);

                    System.out.println("\n========== STRUK PESANAN ==========");
                    System.out.println("Nama Pemesan : " + nama);
                    System.out.println("Jenis Buket  : " + buket.getJenisBuket());
                    System.out.println("Keterangan   : " + buket.infoTambahan());
                    System.out.println("Harga Satuan : Rp" + hargaSatuan);
                    System.out.println("Jumlah Buket : " + jumlah);
                    System.out.println("Total Bayar  : Rp" + total);
                    System.out.println("===================================");

                    String detailTransaksi = nama + " - " + buket.getJenisBuket()
                            + " (" + jumlah + " pcs) : Rp" + total;
                    rekap.tambahTransaksi(detailTransaksi, total);

                    buket = null;
                    break;

                case 2:
                    rekap.cetakRekapAkhir();
                    break;

                case 0:
                    jalan = false;
                    System.out.println("\nTerima kasih, program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
                    break;
            }
        }

        input.close();
        System.gc();
    }
}