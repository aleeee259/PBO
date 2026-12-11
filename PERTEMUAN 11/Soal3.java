import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break; // Keluar dari loop jika input valid
            } catch (InputMismatchException e) {
                // Menangani input yang bukan bilangan bulat terlebih dahulu
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // Membersihkan sisa input invalid pada Scanner
            } catch (Exception e) {
                // Menangani error umum lainnya setelah exception spesifik
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}