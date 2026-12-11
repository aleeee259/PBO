package datamahasiswa;

import java.util.Scanner;

public class mhs{

    public static void main(String[] args) {

    String nama, jurusan;
    int nilai;
    Double ipk;

    Scanner input = new Scanner(System.in);

    System.out.println("==================================");
    System.out.println("Data mahasiswa smt 3");
    System.out.println("==================================");

    System.out.print("Nama mhs : ");
    nama = input.nextLine();

    System.out.print("jurusan : ");
    jurusan = input.nextLine();

    System.out.print("nilai : ");
    nilai = input.nextInt();

    System.out.print("ipk : ");
    ipk = input.nextDouble();

    System.out.println("Nama Mahasiswa : " + nama);
    System.out.println("Jurusan Mahaiswa : " + jurusan);
    System.out.println("Nilai Mahaiswa : " + nilai);
    System.out.println("Ipk Mahaiswa : " + ipk);

    System.out.println("===================================");


    }



}
