import java.util.Scanner;

// Pertemuan 2: Scanner
// Pertemuan 2: Tipe Data, Variabel, Method, dan Ekspresi
class CatatanKeuangan {
    // Pertemuan 2: Tipe Data dan Variabel
    String nama;
    double pemasukan;
    double pengeluaran;

    // Pertemuan 2: Method
    CatatanKeuangan(String n, double p, double k) {
        nama = n;
        pemasukan = p;
        pengeluaran = k;
    }

// Pertemuan 4: Function dan Parameter
    double hitungPersentase(double pPengeluaran, double pPemasukan) {
        // Pertemuan 3: Control Statement
        if (pPemasukan == 0) {
            return 0;
        }

        // Pertemuan 2: Ekspresi
        return (pPengeluaran / pPemasukan) * 100;
    }

// Pertemuan 2: Method
// Pertemuan 3: Control Statement
    void laporan() {
        // Pertemuan 2: Variabel dan Ekspresi
        double saldo = pemasukan - pengeluaran;

        System.out.println("\n===LAPORAN KEUANGAN===");
        System.out.println("Nama: " + nama);
        System.out.println("Pemasukan: Rp" + pemasukan);
        System.out.println("Pengeluaran: Rp" + pengeluaran);
        System.out.println("Saldo: Rp" + saldo);

        // Pertemuan 3: Control Statement
        if (saldo > 0) {
            System.out.println("Uang masih tersisa");
        } else if (saldo < 0) {
            System.out.println("Pengeluaran lebih besar dari pemasukan");
        } else {
            System.out.println("Keuangan seimbang");
        }
    }
}

// Pertemuan 2: Method main dan Scanner
public class projekCatatanKeuangann {
    public static void main(String[] args) {
        // Pertemuan 2: Scanner
        Scanner text = new Scanner(System.in);

        // Pertemuan 2: Scanner, Tipe Data, dan Variabel
        System.out.print("Masukkan nama: ");
        String nama = text.nextLine();

        System.out.print("Masukkan pemasukan: ");
        double pemasukan = text.nextDouble();

        System.out.print("Masukkan pengeluaran: ");
        double pengeluaran = text.nextDouble();

        // Pertemuan 2: Variabel dan pemanggilan Method
        CatatanKeuangan catatan =
            new CatatanKeuangan(nama, pemasukan, pengeluaran);

        catatan.laporan();

// Pertemuan 4: Function dan Parameter
        double hasilPersentase = catatan.hitungPersentase(pengeluaran, pemasukan);
        
        System.out.println("Persentase Pengeluaran terhadap Pemasukan: " + hasilPersentase + "%");

        text.close();
    }
}
