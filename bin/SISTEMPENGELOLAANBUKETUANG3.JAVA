import java.util.ArrayList;
import java.util.Scanner;

// ==========================================
// PERTEMUAN 6: CLASS (MORE CASE STUDIES)
// Class untuk mencatat riwayat pesanan (List/Array Object)
// ==========================================
class PencatatTransaksi {
    private ArrayList<String> daftarPesanan = new ArrayList<>();
    private double totalPendapatan = 0;

    public void tambahTransaksi(String detail, double subtotal) {
        daftarPesanan.add(detail);
        totalPendapatan += subtotal;
    }

    public void cetakRekapAkhir() {
        System.out.println("\n====================================");
        System.out.println("      REKAPITULASI AKHIR PESANAN");
        System.out.println("====================================");
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan yang tercatat.");
        } else {
            for (int i = 0; i < daftarPesanan.size(); i++) {
                System.out.println((i + 1) + ". " + daftarPesanan.get(i));
            }
            System.out.println("------------------------------------");
            System.out.println("TOTAL KESELURUHAN PENDAPATAN: Rp" + totalPendapatan);
        }
        System.out.println("====================================");
    }
}

public class SistemPengelolaanBuket2 {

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
        boolean pesanLagi = true;

        System.out.println("====================================");
        System.out.println(" SISTEM PENGELOLAAN PESANAN BUKET");
        System.out.println("====================================");

        // PERTEMUAN 3: CONTROL STATEMENT
        while (pesanLagi) {

            System.out.println("\nPILIH JENIS BUKET");
            System.out.println("1. Buket Uang  - (Nominal Kustom + Jasa Lipat Rp10000)");
            System.out.println("2. Buket Bunga - Rp75000");
            System.out.println("3. Buket Snack - Rp50000");
            System.out.print("Masukkan pilihan (1-3): ");

            pilihan = input.nextInt();
            input.nextLine();

            // MULTILEVEL INHERITANCE + ENCAPSULATION
            Buket buket;

            if (pilihan == 1) {
                System.out.print("Masukkan nominal uang per buket (Contoh: 150000): Rp");
                double nominalUang = input.nextDouble();
                input.nextLine();

                if (nominalUang < 0) {
                    System.out.println("Nominal uang tidak boleh negatif.");
                    continue;
                }

                // Level 3: BuketUang -> Buket -> Produk
                buket = new BuketUang(nominalUang, 10000);
            } else if (pilihan == 2) {
                // Level 3: BuketBunga -> Buket -> Produk
                buket = new BuketBunga(75000);
            } else if (pilihan == 3) {
                // Level 3: BuketSnack -> Buket -> Produk
                buket = new BuketSnack(50000);
            } else {
                System.out.println("Pilihan tidak valid!");
                continue;
            }

            System.out.print("Masukkan nama pemesan: ");
            nama = input.nextLine();

            System.out.print("Masukkan jumlah buket: ");
            jumlah = input.nextInt();
            input.nextLine();

            if (jumlah <= 0) {
                System.out.println("Jumlah pesanan harus lebih dari 0.");
                continue;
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

            // Menanyakan apakah ingin memesan lagi
            System.out.print("Apakah ingin memesan lagi? (y/t): ");
            String jawaban = input.nextLine();

            if (jawaban.equalsIgnoreCase("t")) {
                pesanLagi = false;
            }

            // PERTEMUAN 7: MEMORY MANAGEMENT
            buket = null;
        }

        // Cetak struk rekapitulasi total di akhir program
        rekap.cetakRekapAkhir();

        System.out.println("\nTerima kasih telah memesan buket!");

        input.close();

        // PERTEMUAN 7: MEMORY MANAGEMENT
        System.gc();
    }
}

// ==========================================
// LEVEL 1 (GRANDPARENT): Produk
// ==========================================
class Produk {
    private String namaProduk;
    private double harga;

    public Produk(String namaProduk, double harga) {
        this.namaProduk = namaProduk;
        setHarga(harga);
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        }
    }
}

// ==========================================
// LEVEL 2 (PARENT): Buket extends Produk
// ==========================================
class Buket extends Produk {
    private String jenisBuket;

    public Buket(String jenisBuket, double harga) {
        super(jenisBuket, harga);
        this.jenisBuket = jenisBuket;
    }

    public String getJenisBuket() {
        return jenisBuket;
    }

    public void setJenisBuket(String jenisBuket) {
        this.jenisBuket = jenisBuket;
        setNamaProduk(jenisBuket);
    }
}

// ==========================================
// LEVEL 3 (CHILD): BuketUang extends Buket
// ==========================================
class BuketUang extends Buket {
    private double nominalUang;
    private double biayaJasaLipat;

    public BuketUang(double nominalUang, double biayaJasaLipat) {
        super("Buket Uang (Nominal Rp" + nominalUang + ")", nominalUang + biayaJasaLipat);
        this.nominalUang = nominalUang;
        this.biayaJasaLipat = biayaJasaLipat;
    }

    public double getNominalUang() {
        return nominalUang;
    }

    public double getBiayaJasaLipat() {
        return biayaJasaLipat;
    }
}

// ==========================================
// LEVEL 3 (CHILD): BuketBunga extends Buket
// ==========================================
class BuketBunga extends Buket {
    public BuketBunga(double harga) {
        super("Buket Bunga", harga);
    }
}

// ==========================================
// LEVEL 3 (CHILD): BuketSnack extends Buket
// ==========================================
class BuketSnack extends Buket {
    public BuketSnack(double harga) {
        super("Buket Snack", harga);
    }
}