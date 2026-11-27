// Ini kelas induknya (superclass), nyimpen data dasar yaitu name
class Person {
    String name = "Alya";
}

// Kelas anak Student: 'extends Person' biar dapet name, terus nambahin major
class Student extends Person {
    String major = "Informatika";
}

// Kelas anak Teacher: 'extends Person' juga, terus nambahin subject
class Teacher extends Person {
    String subject = "PBO";
}

public class MainPerson {
    public static void main(String[] args) {
        // Bikin objek Student, terus cetak name (dari induk) + major (milik sendiri)
        Student s = new Student();
        System.out.println("Nama: " + s.name + ", Jurusan: " + s.major);

        // Bikin objek Teacher, terus cetak name (dari induk) + subject (milik sendiri)
        Teacher t = new Teacher();
        System.out.println("Nama: " + t.name + ", Mapel: " + t.subject);
    }
}