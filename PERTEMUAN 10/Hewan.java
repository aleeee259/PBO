// Kelas induk (superclass) untuk hewan
public class Hewan {
    // Atribut private untuk menjaga enkapsulasi
    private String nama;
    private String habitat;

    // Konstruktor untuk mengisi data awal objek Hewan
    public Hewan(String nama, String habitat) {
        this.nama = nama;
        this.habitat = habitat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    // Method yang akan di-override oleh tiap turunan
    public void makan() {
        System.out.println(nama + " sedang makan di " + habitat + ".");
    }
}