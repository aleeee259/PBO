public class buku {
    String judul;
    String penulis;
    int tahunterbit;

    public buku(String judul, String penulis, int tahunterbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunterbit = tahunterbit;
    }

    public void tampilkanInfo() {
        System.out.println("=== Informasi Buku ===");
        System.out.println("Judul Buku: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Tahun Terbit: " + tahunterbit);
        System.out.println("======================");
    }

    public static void main(String[] args){
        buku buku1 = new buku("Cantik Itu Luka", "Eka Kurniawan", 2002);
        buku buku2 = new buku("Perjalanan Menuju Pulang", "Lala Bohang", 2021);
        buku buku3  = new buku("Sumur", "Eka Kurniawan", 2021);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();
    }
}
    