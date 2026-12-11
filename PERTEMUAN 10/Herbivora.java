// Subclass pertama: hewan pemakan tumbuhan
public class Herbivora extends Hewan {
    private String tumbuhanFavorit;

    public Herbivora(String nama, String habitat, String tumbuhanFavorit) {
        super(nama, habitat);
        this.tumbuhanFavorit = tumbuhanFavorit;
    }

    public String getTumbuhanFavorit() {
        return tumbuhanFavorit;
    }

    public void setTumbuhanFavorit(String tumbuhanFavorit) {
        this.tumbuhanFavorit = tumbuhanFavorit;
    }

    @Override
    public void makan() {
        System.out.println(getNama() + " (Herbivora) di " + getHabitat() + " memakan " + tumbuhanFavorit + ".");
    }
}