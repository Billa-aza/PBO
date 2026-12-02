import java.util.ArrayList;

public class LaporanKeuangan {
    private ArrayList<CatatanKeuangan> data;

    public LaporanKeuangan() {
        data = new ArrayList<>();
    }

    public void tambahTransaksi(CatatanKeuangan catatan) {
        data.add(catatan);
    }

    public double hitungPemasukan() {
        double total = 0;

        for (CatatanKeuangan catatan : data) {
            if (catatan.getJenis().equals("Pemasukan")) {
                total += catatan.getNominal();
            }
        }

        return total;
    }

    public double hitungPengeluaran() {
        double total = 0;

        for (CatatanKeuangan catatan : data) {
            if (catatan.getJenis().equals("Pengeluaran")) {
                total += catatan.getNominal();
            }
        }

        return total;
    }

    public double hitungSaldo() {
        return hitungPemasukan() - hitungPengeluaran();
    }

    public void tampilkanTransaksi() {
        if (data.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        System.out.println("\n===== DAFTAR TRANSAKSI =====");

        for (CatatanKeuangan catatan : data) {
            System.out.println("----------------------------");
            System.out.println("Tanggal  : " + catatan.getTanggal());
            System.out.println("Nama     : " + catatan.getNama());
            System.out.println("Jenis    : " + catatan.getJenis());
            System.out.println("Kategori : " + catatan.getKategori());
            System.out.println("Nominal  : Rp" + catatan.getNominal());
        }
    }

    public void tampilkanSaldo() {
        System.out.println("\n===== SALDO KEUANGAN =====");
        System.out.println("Total Pemasukan  : Rp" + hitungPemasukan());
        System.out.println("Total Pengeluaran: Rp" + hitungPengeluaran());
        System.out.println("Saldo Akhir      : Rp" + hitungSaldo());
    }

    public void laporanLabaRugi() {
        double pemasukan = hitungPemasukan();
        double pengeluaran = hitungPengeluaran();
        double hasil = pemasukan - pengeluaran;

        System.out.println("\n===== LAPORAN LABA RUGI SEDERHANA =====");
        System.out.println("Total Pemasukan  : Rp" + pemasukan);
        System.out.println("Total Pengeluaran: Rp" + pengeluaran);
        System.out.println("----------------------------------------");

        if (hasil > 0) {
            System.out.println("Surplus           : Rp" + hasil);
        } else if (hasil < 0) {
            System.out.println("Defisit           : Rp" + Math.abs(hasil));
        } else {
            System.out.println("Keuangan seimbang.");
        }
    }

    public void laporanBulanan(String bulan) {
        double pemasukan = 0;
        double pengeluaran = 0;

        for (CatatanKeuangan catatan : data) {
            if (catatan.getTanggal().startsWith(bulan)) {
                if (catatan.getJenis().equals("Pemasukan")) {
                    pemasukan += catatan.getNominal();
                } else if (catatan.getJenis().equals("Pengeluaran")) {
                    pengeluaran += catatan.getNominal();
                }
            }
        }

        System.out.println("\n===== LAPORAN BULANAN =====");
        System.out.println("Bulan             : " + bulan);
        System.out.println("Total Pemasukan   : Rp" + pemasukan);
        System.out.println("Total Pengeluaran : Rp" + pengeluaran);
        System.out.println("Saldo Bulanan     : Rp" + (pemasukan - pengeluaran));
    }
}
