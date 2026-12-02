import java.util.Scanner;

class Person {
    String nama;

    void tampilkanNama() {
        System.out.println("Nama: " + nama);
    }
}

class Customer extends Person {
    String jenisPelanggan;

    void tampilkanData() {
        System.out.println("Jenis Pelanggan: " + jenisPelanggan);
    }
}

class Employee extends Person {
    String jabatan;

    void tampilkanData() {
        System.out.println("Jabatan: " + jabatan);
    }
}

class Supplier extends Person {
    String jenisBarang;

    void tampilkanData() {
        System.out.println("Jenis Barang: " + jenisBarang);
    }
}

public class MainPerson {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Customer pelanggan = new Customer();
        Employee karyawan = new Employee();
        Supplier pemasok = new Supplier();

        System.out.println("=== INPUT DATA CUSTOMER ===");
        System.out.print("Masukkan nama: ");
        pelanggan.nama = input.nextLine();

        System.out.print("Jenis pelanggan: ");
        pelanggan.jenisPelanggan = input.nextLine();

        System.out.println("\n=== INPUT DATA EMPLOYEE ===");
        System.out.print("Masukkan nama: ");
        karyawan.nama = input.nextLine();

        System.out.print("Jabatan: ");
        karyawan.jabatan = input.nextLine();

        System.out.println("\n=== INPUT DATA SUPPLIER ===");
        System.out.print("Masukkan nama: ");
        pemasok.nama = input.nextLine();

        System.out.print("Jenis barang: ");
        pemasok.jenisBarang = input.nextLine();

        System.out.println("\n===== DATA CUSTOMER =====");
        pelanggan.tampilkanNama();
        pelanggan.tampilkanData();

        System.out.println("\n===== DATA EMPLOYEE =====");
        karyawan.tampilkanNama();
        karyawan.tampilkanData();

        System.out.println("\n===== DATA SUPPLIER =====");
        pemasok.tampilkanNama();
        pemasok.tampilkanData();

        input.close();
    }
}
