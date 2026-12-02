import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LaporanKeuangan laporan = new LaporanKeuangan();

        int pilihan;

        do {
            System.out.println("\n===== SISTEM AKUNTANSI SEDERHANA =====");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Tampilkan Semua Transaksi");
            System.out.println("3. Tampilkan Saldo");
            System.out.println("4. Laporan Laba Rugi");
            System.out.println("5. Laporan Bulanan");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n===== TAMBAH TRANSAKSI =====");

                    System.out.print("Tanggal (yyyy-MM-dd): ");
                    String tanggal = input.nextLine();

                    System.out.print("Nama transaksi: ");
                    String nama = input.nextLine();

                    System.out.println("Jenis transaksi:");
                    System.out.println("1. Pemasukan");
                    System.out.println("2. Pengeluaran");
                    System.out.print("Pilih jenis: ");
                    int pilihanJenis = input.nextInt();
                    input.nextLine();

                    String jenis;

                    if (pilihanJenis == 1) {
                        jenis = "Pemasukan";
                    } else if (pilihanJenis == 2) {
                        jenis = "Pengeluaran";
                    } else {
                        System.out.println("Pilihan jenis tidak valid.");
                        break;
                    }

                    System.out.print("Kategori: ");
                    String kategori = input.nextLine();

                    System.out.print("Nominal: Rp");
                    double nominal = input.nextDouble();
                    input.nextLine();

                    CatatanKeuangan catatan;

                    if (jenis.equals("Pemasukan")) {
                        catatan = new Pemasukan(
                                tanggal, nama, kategori, nominal);
                    } else {
                        catatan = new Pengeluaran(
                                tanggal, nama, kategori, nominal);
                    }

                    laporan.tambahTransaksi(catatan);

                    System.out.println("Transaksi berhasil ditambahkan.");
                    break;

                case 2:
                    laporan.tampilkanTransaksi();
                    break;

                case 3:
                    laporan.tampilkanSaldo();
                    break;

                case 4:
                    laporan.laporanLabaRugi();
                    break;

                case 5:
                    System.out.print("Masukkan bulan (yyyy-MM): ");
                    String bulan = input.nextLine();

                    laporan.laporanBulanan(bulan);
                    break;

                case 6:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan menu tidak valid.");
            }

        } while (pilihan != 6);

        input.close();
    }
}
