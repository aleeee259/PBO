// ==========================================
// PARENT CLASS: Buket (Hierarchical Inheritance)
// ==========================================
class Buket {

    private String jenisBuket;
    private double harga;

    public Buket(String jenisBuket, double harga) {
        this.jenisBuket = jenisBuket;
        setHarga(harga);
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
}