public class BuketSnack extends Buket {
    private int isiSnack;

    public BuketSnack() {
        super("Buket Snack", 50000);
        this.isiSnack = 6;
    }

    public BuketSnack(double harga, int isiSnack) {
        super("Buket Snack", harga);
        this.isiSnack = isiSnack;
    }

    public int getIsiSnack() {
        return isiSnack;
    }

    public void setIsiSnack(int isiSnack) {
        if (isiSnack > 0) {
            this.isiSnack = isiSnack;
        }
    }

    @Override
    public double hitungHargaSatuan(int jumlah) {
        // Potongan Rp3.000 per buket kalau pesan minimal 4 buket
        if (jumlah >= 4) {
            return getHarga() - 3000;
        }
        return getHarga();
    }

    @Override
    public String infoTambahan() {
        return "Isi " + isiSnack + " item snack";
    }
}