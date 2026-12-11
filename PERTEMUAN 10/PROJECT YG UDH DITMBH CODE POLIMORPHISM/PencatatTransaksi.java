public class PencatatTransaksi {
    private String daftarPesanan;
    private int jumlahTransaksi;
    private double totalPendapatan;

    public PencatatTransaksi() {
        this.daftarPesanan = "";
        this.jumlahTransaksi = 0;
        this.totalPendapatan = 0;
    }

    public String getDaftarPesanan() {
        return daftarPesanan;
    }

    public void setDaftarPesanan(String daftarPesanan) {
        this.daftarPesanan = daftarPesanan;
    }

    public int getJumlahTransaksi() {
        return jumlahTransaksi;
    }

    public void setJumlahTransaksi(int jumlahTransaksi) {
        if (jumlahTransaksi >= 0) {
            this.jumlahTransaksi = jumlahTransaksi;
        }
    }

    public double getTotalPendapatan() {
        return totalPendapatan;
    }

    public void setTotalPendapatan(double totalPendapatan) {
        if (totalPendapatan >= 0) {
            this.totalPendapatan = totalPendapatan;
        }
    }

    public void tambahTransaksi(String detail, double subtotal) {
        this.jumlahTransaksi++;
        this.totalPendapatan += subtotal;
        this.daftarPesanan += this.jumlahTransaksi + ". " + detail + "\n";
    }

    public void cetakRekapAkhir() {
        System.out.println("\n========== REKAPITULASI PESANAN ==========");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi masuk.");
        } else {
            System.out.print(daftarPesanan);
            System.out.println("------------------------------------------");
            System.out.println("Total Transaksi : " + jumlahTransaksi);
            System.out.println("Total Pendapatan: Rp" + totalPendapatan);
        }
        System.out.println("==========================================");
    }
}