import java.util.ArrayList;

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