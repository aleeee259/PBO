// Subclass ketiga: hewan pemakan tumbuhan dan daging
public class Omnivora extends Hewan {
    private String menuCampuran;

    public Omnivora(String nama, String habitat, String menuCampuran) {
        super(nama, habitat);
        this.menuCampuran = menuCampuran;
    }

    public String getMenuCampuran() {
        return menuCampuran;
    }

    public void setMenuCampuran(String menuCampuran) {
        this.menuCampuran = menuCampuran;
    }

    @Override
    public void makan() {
        System.out.println(getNama() + " (Omnivora) di " + getHabitat() + " menyantap " + menuCampuran + ".");
    }
}