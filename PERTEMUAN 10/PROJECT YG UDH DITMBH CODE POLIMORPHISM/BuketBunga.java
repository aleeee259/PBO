public class BuketBunga extends Buket {
    private String jenisBunga;

    public BuketBunga() {
        super("Buket Bunga", 75000);
        this.jenisBunga = "Mawar";
    }

    public BuketBunga(double harga, String jenisBunga) {
        super("Buket Bunga", harga);
        this.jenisBunga = jenisBunga;
    }

    public String getJenisBunga() {
        return jenisBunga;
    }

    public void setJenisBunga(String jenisBunga) {
        this.jenisBunga = jenisBunga;
    }

    @Override
    public double hitungHargaSatuan(int jumlah) {
        // Diskon Rp5.000 per buket kalau pesan minimal 3 buket
        if (jumlah >= 3) {
            return getHarga() - 5000;
        }
        return getHarga();
    }

    @Override
    public String infoTambahan() {
        return "Bunga pilihan: " + jenisBunga;
    }
}