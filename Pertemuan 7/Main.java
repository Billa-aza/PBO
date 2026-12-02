import java.util.ArrayList;
import java.util.Scanner;

// CLASS UTAMA: program dijalankan dari class Main
public class Main {

    // MAIN METHOD: titik awal program Java
    public static void main(String[] args) {

        // OBJECT: membuat Scanner untuk menerima input pengguna
        Scanner text = new Scanner(System.in);

        // OBJECT: membuat daftar transaksi yang bisa bertambah
        ArrayList<CatatanKeuangan> data = new ArrayList<>();

        // OBJECT: membuat objek untuk mengolah laporan
        LaporanKeuangan laporan = new LaporanKeuangan();

        // VARIABEL untuk menyimpan pilihan menu
        int pilihan;

        // PERULANGAN DO-WHILE: menu terus muncul sampai pengguna keluar
        do {
            System.out.println("\n=== SISTEM AKUNTANSI SEDERHANA ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Lihat Semua Transaksi");
            System.out.println("3. Lihat Saldo Kas");
            System.out.println("4. Laporan Laba Rugi");
            System.out.println("5. Laporan Bulanan");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = text.nextInt();
            text.nextLine(); // Membersihkan sisa input

            // PERCABANGAN: menjalankan menu sesuai pilihan
            if (pilihan == 1) {

                // INPUT: meminta tanggal transaksi
                System.out.print("Masukkan tanggal (YYYY-MM-DD): ");
                String tanggal = text.nextLine();

                System.out.print("Masukkan nama transaksi: ");
                String nama = text.nextLine();

                System.out.println("Jenis Transaksi:");
                System.out.println("1. Pemasukan");
                System.out.println("2. Pengeluaran");
                System.out.print("Pilih jenis: ");

                int pilihJenis = text.nextInt();
                text.nextLine();

                // VARIABEL untuk menyimpan jenis transaksi
                String jenis;

                // PERCABANGAN: menentukan jenis transaksi
                if (pilihJenis == 1) {
                    jenis = "Pemasukan";
                } else if (pilihJenis == 2) {
                    jenis = "Pengeluaran";
                } else {
                    System.out.println("Jenis transaksi tidak valid.");
                    continue; // Kembali ke awal menu
                }

                System.out.print("Masukkan kategori: ");
                String kategori = text.nextLine();

                System.out.print("Masukkan nominal: Rp");
                double nominal = text.nextDouble();
                text.nextLine();

                // PERCABANGAN: validasi nominal
                if (nominal <= 0) {
                    System.out.println("Nominal harus lebih dari 0.");
                } else {

                    // OBJECT: membuat objek transaksi baru
                    CatatanKeuangan catatan = new CatatanKeuangan(
                            tanggal, nama, jenis, kategori, nominal);

                    // Menambahkan transaksi ke dalam ArrayList
                    data.add(catatan);

                    System.out.println("Transaksi berhasil ditambahkan.");
                }

            } else if (pilihan == 2) {

                // MEMANGGIL METHOD untuk menampilkan transaksi
                laporan.tampilkanTransaksi(data);

            } else if (pilihan == 3) {

                // MEMANGGIL METHOD untuk menampilkan saldo
                laporan.tampilkanSaldo(data);

            } else if (pilihan == 4) {

                // MEMANGGIL METHOD laporan laba rugi
                laporan.laporanLabaRugi(data);

            } else if (pilihan == 5) {

                // INPUT bulan yang ingin diperiksa
                System.out.print("Masukkan bulan (YYYY-MM): ");
                String bulan = text.nextLine();

                // MEMANGGIL METHOD laporan bulanan
                laporan.laporanBulanan(data, bulan);

            } else if (pilihan == 6) {

                System.out.println("Program selesai.");

            } else {

                // Pilihan selain menu 1 sampai 6
                System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 6);

        // Menutup Scanner setelah program selesai
        text.close();
    }
}