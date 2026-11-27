// Ini kelas induknya (superclass), punya atribut type sama method showType()
class Fruits {
    String type = "Buah";

    void showType() {
        System.out.println("Jenis: " + type);
    }
}

// Kelas anak Apple: 'extends Fruits' biar bisa pake showType(), terus nambahin warna
class Apple extends Fruits {
    String color = "Merah";
}

// Kelas anak Banana: 'extends Fruits' juga, terus nambahin warna sendiri
class Banana extends Fruits {
    String color = "Kuning";
}

public class MainFruits {
    public static void main(String[] args) {
        // Bikin objek Apple, panggil showType() dari induknya, terus cetak warnanya
        Apple a = new Apple();
        a.showType();
        System.out.println("Apel warna: " + a.color);

        // Bikin objek Banana, panggil showType() dari induknya, terus cetak warnanya
        Banana b = new Banana();
        b.showType();
        System.out.println("Pisang warna: " + b.color);
    }
}