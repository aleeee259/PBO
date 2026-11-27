// Ini kelas induknya (superclass), nyimpen gaji dasar
class Employee {
    int salary = 8000000;
}

// Kelas anak pertama: pake 'extends' biar dapet salary dari Employee, terus nambahin benefits
class Lecturer extends Employee {
    int benefits = 5000000;
}

// Kelas anak kedua: juga 'extends Employee', terus nambahin allowance
class Staff extends Employee {
    int allowance = 1500000;
}

public class MainEmployee {
    public static void main(String[] args) {
        // Bikin objek Lecturer, terus cetak gaji (warisan) dan benefit-nya
        Lecturer l = new Lecturer();
        System.out.println("Lecturer Salary  : " + l.salary);
        System.out.println("Lecturer Benefit : " + l.benefits);

        // Bikin objek Staff, terus cetak gaji (warisan) dan allowance-nya
        Staff s = new Staff();
        System.out.println("Staff Salary     : " + s.salary);
        System.out.println("Staff Allowance  : " + s.allowance);
    }
}