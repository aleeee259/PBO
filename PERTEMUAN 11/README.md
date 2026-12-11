-- Latihan Pertemuan 11 : Exception Handling

## SOAL 1 Tebak Output
-- OUTPUT DI CONSOLE :
A
C
D
E
Apakah baris "B" ikut tercetak?
Baris "B" tidak ikut tercetak. Pada baris System.out.println(angka[3]);, program mencoba mengakses indeks ke-3 dari array {10, 20, 30} (indeks valid hanya 0 sampai 2). Hal ini memicu ArrayIndexOutOfBoundsException, sehingga eksekusi di dalam blok try langsung berhenti pada baris tersebut dan melompat ke blok catch. Setelah catch mencetak "C", blok finally tetap dijalankan dan mencetak "D", lalu program melanjutkan eksekusi di luar blok dan mencetak "E".


## SOAL 2 Identifikasi Jenis Exception
1. int hasil = 15 / 0; -> ArithmeticException (pembagian bilangan bulat dengan nol).  
2. String nama = null; System.out.println(nama.length()); -> NullPointerException (mengakses method/properti pada referensi objek yang bernilai null). 
3. int nilai = Integer.parseInt("sepuluh"); -> NumberFormatException (string "sepuluh" tidak dapat dikonversi menjadi bilangan bulat int).   
4. int[] data = {1, 2}; System.out.println(data[5]); -> ArrayIndexOutOfBoundsException (indeks 5 berada di luar batas indeks array berukuran 2, yaitu 0..1).    

## SOAL 3 Cari dan Perbaiki Bug (Debugging)
2 Kesalahan pada Kode Awal
    1. Urutan blok catch terbalik (Exception berada di atas InputMismatchException):Exception adalah superclass dari InputMismatchException. Jika catch (Exception e) diletakkan lebih dulu, maka setiap InputMismatchException akan langsung ditangkap oleh catch (Exception e) sehingga blok catch (InputMismatchException e) di bawahnya menjadi unreachable / tidak pernah terpanggil dengan pesan spesifiknya.
    2. Buffer Scanner tidak dibersihkan saat terjadi InputMismatchException:
    Ketika pengguna memasukkan teks (bukan angka), sc.nextInt() gagal membaca token tersebut dan menyisakannya di buffer input. Tanpa memanggil sc.nextLine() di blok catch (InputMismatchException e), input invalid tersebut akan terus tersisa dan berpotensi memicu error berulang pada iterasi berikutnya.

KODE PERBAIKAN :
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

## SOAL 4 Penggunaan throw dan throws
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

## SOAL 5 Praktik Ngoding (Multi-catch + Loop + finally)
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian a / b = " + hasil);
                break; // Keluar dari loop jika pembagian berhasil
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine(); // Kosongkan buffer Scanner yang bermasalah
            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol (b tidak boleh 0)!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
