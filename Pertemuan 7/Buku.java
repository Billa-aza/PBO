import java.util.Scanner;

public class Buku {

    String judul;
    String namaPenulis;
    int tahunTerbit;

    public Buku(String judul, String namaPenulis, int tahunTerbit) {
        this.judul = judul;
        this.namaPenulis = namaPenulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul Buku        : " + judul);
        System.out.println("Penulis Buku      : " + namaPenulis);
        System.out.println("Tahun Terbit Buku : " + tahunTerbit);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);

        String judul1, judul2;
        String namaPenulis1, namaPenulis2;
        int tahunTerbit1, tahunTerbit2;

        System.out.println("=== Buku Ke-1 ===");
        System.out.print("Masukkan Judul    : ");
        judul1 = text.nextLine();

        System.out.print("Nama Penulis      : ");
        namaPenulis1 = text.nextLine();

        System.out.print("Tahun Terbit Buku : ");
        tahunTerbit1 = text.nextInt();
        text.nextLine();

        System.out.println("\n=== Buku Ke-2 ===");
        System.out.print("Masukkan Judul    : ");
        judul2 = text.nextLine();

        System.out.print("Nama Penulis      : ");
        namaPenulis2 = text.nextLine();

        System.out.print("Tahun Terbit Buku : ");
        tahunTerbit2 = text.nextInt();

        Buku buku1 = new Buku(judul1, namaPenulis1, tahunTerbit1);
        Buku buku2 = new Buku(judul2, namaPenulis2, tahunTerbit2);
        
        System.out.println("\n");
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();

        text.close();
    }
}