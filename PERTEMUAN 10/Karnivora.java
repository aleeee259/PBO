// Subclass kedua: hewan pemakan daging
public class Karnivora extends Hewan {
    private String mangsaUtama;

    public Karnivora(String nama, String habitat, String mangsaUtama) {
        super(nama, habitat);
        this.mangsaUtama = mangsaUtama;
    }

    public String getMangsaUtama() {
        return mangsaUtama;
    }

    public void setMangsaUtama(String mangsaUtama) {
        this.mangsaUtama = mangsaUtama;
    }

    @Override
    public void makan() {
        System.out.println(getNama() + " (Karnivora) di " + getHabitat() + " berburu " + mangsaUtama + ".");
    }
}