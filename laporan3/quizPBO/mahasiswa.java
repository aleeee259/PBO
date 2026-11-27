public class mahasiswa{

    private String nim;
    private String nama;
    private double nilaitugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public mahasiswa(String nim. String nama, double nilaitugas, double nilaiUTS, double nilaiUAS){
        this.nim = nim;
        this.nama = nama;
        setnilaitugas(nilaitugas);
        setnilaiUTS(nilaiUTS);
        setnilaiUAS(nilaiUAS);
    }

    public String getNim(){
        return nim;
    }
    public void setNim(String nim){
        this.nim = nim;
    }
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public double getnilaitugas(){
        return nilaitugas;
    }
    public void setnilaitugas(double nilaitugas){
        if(nilaitugas >= 0 && nilaitugas <= 100){
            this.nilaitugas = nilaitugas;
        }
    }
    public double getnilaiUTS(){
        return nilaiUTS;
    }
    public void setnilaiUTS(double nilaiUTS){
        if(nilaiUTS >= 0 && nilaiUTS <= 100){
            this.nilaiUTS = nilaiUTS;
        }
    }
     public void setnilaiUAS(double nilaiUAS){
        if(nilaiUAS >= 0 && nilaiUAS <= 100){
            this.nilaiUAS = nilaiUAS;
        }
    }
    public double hitungNilaiAkhir(){
        return (0.3 * nilaitugas) + (0.3 * nilaiUTS) + (0.4 * nilaiUAS);
    }

    public String tentukan status(){
        if (hitungNilaiAkhir() >= 60){
            return "EAKKKKK SELAMAT ANDA LULUS";
        }
        else{
            return "YAAAHHHHH MAAF YA ANDA TIDAK LULUS";
        }
    }

    public void tampilkandata(){
        System.out.println("=======HASIL PENILAIAN MAHASISWA=======");
        System.out.println("nim : " + nim);
        System.out.println("nama : " + nama);
        System.out.println("nilai tugas : " + nilaitugas);
        System.out.println("nilai UTS : " + nilaiUTS);
        System.out.println("nilai UAS : " + nilaiUAS);
        System.out.println("Nilai Akhir : " + hitungNilaiAkhir());
        System.out.println("Status : " + tentukanStatus());
    }

    public static void main(String[] args){
        mahasiswa mhs = new mahasiswa("20250801", "Alya Khaerunisa", 80, 75, 90);

        mhs.tampilkandata();
    }
}       










    
    
    

