import java.util.Scanner;

// Program Utama
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan;

        do {
            System.out.println("\n=== PROGRAM PERKEMBANGBIAKAN HEWAN AIR ===");
            System.out.println("1. Ovipar (Bertelur)");
            System.out.println("2. Vivipar (Melahirkan)");
            System.out.println("3. Ovovivipar (Bertelur dan Melahirkan)");
            System.out.println("4. Keluar");

            System.out.print("Pilih jenis perkembangbiakan: ");
            pilihan = input.nextInt();

            // Memilih objek berdasarkan input pengguna
            HewanAir hewan = null;

            switch (pilihan) {
                case 1:
                    hewan = new Ovipar();
                    break;

                case 2:
                    hewan = new Vivipar();
                    break;

                case 3:
                    hewan = new Ovovivipar();
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

            // Memanggil method melalui method perantara
            if (hewan != null) {
                tampilkanInformasi(hewan);
            }

        } while (pilihan != 4);

        input.close();
    }

    // Method perantara untuk mengakses protected
    public static void tampilkanInformasi(HewanAir hewan) {
        hewan.berkembangBiak();
    }
}