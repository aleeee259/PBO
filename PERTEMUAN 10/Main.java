import java.util.Scanner;

// Kelas utama untuk input data satu per satu lewat Scanner dan menguji polymorphism
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Input data objek pertama (Herbivora)
        System.out.println("--- Input Herbivora ---");
        System.out.print("Masukkan nama hewan: ");
        String namaHerbivora = input.nextLine();

        System.out.print("Masukkan habitat: ");
        String habitatHerbivora = input.nextLine();

        System.out.print("Masukkan tumbuhan favorit: ");
        String tumbuhanFavorit = input.nextLine();

        Hewan hewan1 = new Herbivora(namaHerbivora, habitatHerbivora, tumbuhanFavorit);

        // 2. Input data objek kedua (Karnivora)
        System.out.println("\n--- Input Karnivora ---");
        System.out.print("Masukkan nama hewan: ");
        String namaKarnivora = input.nextLine();

        System.out.print("Masukkan habitat: ");
        String habitatKarnivora = input.nextLine();

        System.out.print("Masukkan mangsa utama: ");
        String mangsaUtama = input.nextLine();

        Hewan hewan2 = new Karnivora(namaKarnivora, habitatKarnivora, mangsaUtama);

        // 3. Input data objek ketiga (Omnivora)
        System.out.println("\n--- Input Omnivora ---");
        System.out.print("Masukkan nama hewan: ");
        String namaOmnivora = input.nextLine();

        System.out.print("Masukkan habitat: ");
        String habitatOmnivora = input.nextLine();

        System.out.print("Masukkan menu campuran: ");
        String menuCampuran = input.nextLine();

        Hewan hewan3 = new Omnivora(namaOmnivora, habitatOmnivora, menuCampuran);

        // Menampilkan hasil method makan() secara polymorphic
        System.out.println("\n=== Hasil Perilaku Makan ===");
        hewan1.makan();
        hewan2.makan();
        hewan3.makan();

        // Uji setter lewat input Scanner untuk hewan1
        System.out.println("\n=== Update Nama & Habitat Hewan 1 ===");
        System.out.print("Masukkan nama baru: ");
        String namaBaru = input.nextLine();

        System.out.print("Masukkan habitat baru: ");
        String habitatBaru = input.nextLine();

        hewan1.setNama(namaBaru);
        hewan1.setHabitat(habitatBaru);

        System.out.println("\n=== Hasil Setelah Diubah ===");
        hewan1.makan();

        input.close();
    }
}