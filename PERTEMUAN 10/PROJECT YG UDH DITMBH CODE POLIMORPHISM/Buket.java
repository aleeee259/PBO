public class Buket {
    private String jenisBuket;
    private double harga;

    public Buket() {
        this.jenisBuket = "Buket Umum";
        this.harga = 0;
    }

    public Buket(String jenisBuket, double harga) {
        this.jenisBuket = jenisBuket;
        this.harga = harga;
    }

    public String getJenisBuket() {
        return jenisBuket;
    }

    public void setJenisBuket(String jenisBuket) {
        this.jenisBuket = jenisBuket;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        }
    }

    public double hitungHargaSatuan(int jumlah) {
        return this.harga;
    }

    public String infoTambahan() {
        return "Standar kemasan buket";
    }
}