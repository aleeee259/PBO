public class BuketUang extends Buket {
    private double nominalUang;
    private double biayaRangkai;

    public BuketUang() {
        super("Buket Uang", 0);
        this.nominalUang = 0;
        this.biayaRangkai = 15000;
    }

    public BuketUang(double nominalUang, double biayaRangkai) {
        super("Buket Uang", nominalUang + biayaRangkai);
        this.nominalUang = nominalUang;
        this.biayaRangkai = biayaRangkai;
        setHarga(nominalUang + biayaRangkai);
    }

    public double getNominalUang() {
        return nominalUang;
    }

    public void setNominalUang(double nominalUang) {
        if (nominalUang >= 0) {
            this.nominalUang = nominalUang;
            setHarga(this.nominalUang + this.biayaRangkai);
        }
    }

    public double getBiayaRangkai() {
        return biayaRangkai;
    }

    public void setBiayaRangkai(double biayaRangkai) {
        if (biayaRangkai >= 0) {
            this.biayaRangkai = biayaRangkai;
            setHarga(this.nominalUang + this.biayaRangkai);
        }
    }

    @Override
    public double hitungHargaSatuan(int jumlah) {
        return getHarga();
    }

    @Override
    public String infoTambahan() {
        return "Nominal uang Rp" + nominalUang + " + jasa rangkai Rp" + biayaRangkai;
    }
}