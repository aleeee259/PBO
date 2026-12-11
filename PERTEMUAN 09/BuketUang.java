// ==========================================
// CHILD CLASS 1: BuketUang extends Buket
// ==========================================
class BuketUang extends Buket {
    private double nominalUang;

    public BuketUang(double nominalUang) {
        super("Buket Uang (Nominal Rp" + nominalUang + ")", nominalUang);
        this.nominalUang = nominalUang;
    }

    public double getNominalUang() {
        return nominalUang;
    }
}