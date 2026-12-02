import java.util.ArrayList;

// CLASS: berisi fungsi untuk mengolah laporan keuangan
public class LaporanKeuangan {

    // METHOD / FUNCTION: menghitung seluruh pemasukan
    // Parameter data berisi daftar transaksi
    public double hitungPemasukan(ArrayList<CatatanKeuangan> data) {
        double total = 0;

        // PERULANGAN FOR: memeriksa setiap transaksi
        for (int i = 0; i < data.size(); i++) {

            // PERCABANGAN: memeriksa apakah transaksi pemasukan
            if (data.get(i).getJenis().equals("Pemasukan")) {
                total = total + data.get(i).getNominal();
            }
        }

        // Mengembalikan hasil perhitungan
        return total;
    }

    // METHOD / FUNCTION: menghitung seluruh pengeluaran
    public double hitungPengeluaran(ArrayList<CatatanKeuangan> data) {
        double total = 0;

        // PERULANGAN FOR
        for (int i = 0; i < data.size(); i++) {

            // PERCABANGAN: memeriksa transaksi pengeluaran
            if (data.get(i).getJenis().equals("Pengeluaran")) {
                total = total + data.get(i).getNominal();
            }
        }

        return total;
    }

    // METHOD / FUNCTION: menghitung saldo kas
    public double hitungSaldo(ArrayList<CatatanKeuangan> data) {

        // Saldo = pemasukan - pengeluaran
        return hitungPemasukan(data) - hitungPengeluaran(data);
    }

    // METHOD: menampilkan semua transaksi
    public void tampilkanTransaksi(ArrayList<CatatanKeuangan> data) {
        System.out.println("\n=== DAFTAR TRANSAKSI ===");

        // PERCABANGAN: memeriksa apakah daftar transaksi kosong
        if (data.size() == 0) {
            System.out.println("Belum ada transaksi.");
        } else {

            // PERULANGAN FOR: menampilkan setiap transaksi
            for (int i = 0; i < data.size(); i++) {
                System.out.println("\nTransaksi ke-" + (i + 1));

                // GETTER digunakan untuk mengambil data transaksi
                System.out.println("Tanggal: " + data.get(i).getTanggal());
                System.out.println("Nama: " + data.get(i).getNama());
                System.out.println("Jenis: " + data.get(i).getJenis());
                System.out.println("Kategori: " + data.get(i).getKategori());
                System.out.println("Nominal: Rp" + data.get(i).getNominal());
            }
        }
    }

    // METHOD: menampilkan ringkasan saldo kas
    public void tampilkanSaldo(ArrayList<CatatanKeuangan> data) {
        System.out.println("\n=== SALDO KAS ===");

        System.out.println("Total Pemasukan: Rp"
                + hitungPemasukan(data));

        System.out.println("Total Pengeluaran: Rp"
                + hitungPengeluaran(data));

        System.out.println("Saldo Kas: Rp" + hitungSaldo(data));
    }

    // METHOD: menampilkan laporan laba rugi sederhana
    public void laporanLabaRugi(ArrayList<CatatanKeuangan> data) {
        double pemasukan = hitungPemasukan(data);
        double pengeluaran = hitungPengeluaran(data);

        // VARIABEL untuk menyimpan hasil perhitungan
        double hasil = pemasukan - pengeluaran;

        System.out.println("\n=== LAPORAN LABA RUGI SEDERHANA ===");
        System.out.println("Total Pendapatan: Rp" + pemasukan);
        System.out.println("Total Beban: Rp" + pengeluaran);
        System.out.println("Laba/Rugi: Rp" + hasil);

        // PERCABANGAN: menentukan laba, rugi, atau impas
        if (hasil > 0) {
            System.out.println("Keterangan: Laba");
        } else if (hasil < 0) {
            System.out.println("Keterangan: Rugi");
        } else {
            System.out.println("Keterangan: Impas");
        }
    }

    // METHOD: menampilkan laporan berdasarkan bulan
    // Parameter bulan digunakan untuk menentukan bulan yang dicari
    public void laporanBulanan(
            ArrayList<CatatanKeuangan> data, String bulan) {

        double pemasukan = 0;
        double pengeluaran = 0;

        // PERULANGAN FOR: memeriksa setiap transaksi
        for (int i = 0; i < data.size(); i++) {

            // PERCABANGAN: memilih transaksi sesuai bulan
            if (data.get(i).getTanggal().startsWith(bulan)) {

                if (data.get(i).getJenis().equals("Pemasukan")) {
                    pemasukan = pemasukan + data.get(i).getNominal();
                } else {
                    pengeluaran = pengeluaran + data.get(i).getNominal();
                }
            }
        }

        System.out.println("\n=== LAPORAN BULANAN ===");
        System.out.println("Bulan: " + bulan);
        System.out.println("Total Pemasukan: Rp" + pemasukan);
        System.out.println("Total Pengeluaran: Rp" + pengeluaran);
        System.out.println("Saldo Bulan Ini: Rp"
                + (pemasukan - pengeluaran));
    }
}