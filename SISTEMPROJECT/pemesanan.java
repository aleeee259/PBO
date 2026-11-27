public class pemesanan {
    public static void main(String[] args) {
        // Variable & Data Type
        String namaPemesan = "Siti Aisyah";
        int lembarUang = 10;            // Jumlah lembar uang dalam buket
        double nominalPerLembar = 50000.0; // Nominal pecahan uang (Rp)
        double biayaJasa = 35000.0;     // Biaya pembuatan buket
        
        // Expression & Operation
        double totalNilaiUang = lembarUang * nominalPerLembar;
        double totalHargaBuket = totalNilaiUang + biayaJasa;

        // Output Informasi Pesanan
        System.out.println("=== PERTEMUAN 2: DATA TYPE, VARIABLE & EXPRESSION ===");
        System.out.println("Nama Pemesan    : " + namaPemesan);
        System.out.println("Jumlah Lembar   : " + lembarUang + " lembar");
        System.out.println("Nominal Uang    : Rp " + nominalPerLembar);
        System.out.println("Total Uang Buket: Rp " + totalNilaiUang);
        System.out.println("Biaya Jasa      : Rp " + biayaJasa);
        System.out.println("Total Bayar     : Rp " + totalHargaBuket);
    }
}

