import java.util.Scanner;

class CatatanKeuangan {
    String nama;
    double pemasukkan;
    double pengeluaran;

    CatatanKeuangan(String a, double b, double c) {
        nama = a;
        pemasukkan = b;
        pengeluaran = c;
    } 

    double hitungPersentase (double pPengeluaran, double pPemasukkan) {
        if (pPemasukkan == 0) {
            return 0;
        }

        return (pPengeluaran / pPemasukkan) * 100;
    }

    void laporan() {
        double saldo = pemasukkan - pengeluaran;

        System.out.println("\n===LAPORAN KEUANGAN===");
        System.out.println("Nama: " + nama);
        System.out.println("Pemasukan: Rp" + pemasukkan);
        System.out.println("Pengeluaran: Rp" + pengeluaran);
        System.out.println("Saldo: Rp" + saldo);

        if (saldo > 0) {
            System.out.println ("Uang masih tersisa");
        } else if (saldo < 0) {
            System.out.println ("Pengeluaran lebih besar daripada pemasukkan.");
        } else {
            System.out.println ("Pemasukkan dan Pengeluaran seimbang.");
        }
    }
}

public class liveLaporanKeuangan {
    public static void main (String [] args) {
        Scanner text = new Scanner (System.in);

        System.out.print("Masukkan nama: ");
        String nama = text.nextLine();

        System.out.print("Pemasukkan: ");
        double pemasukkan = text.nextDouble();

        System.out.print("Pengeluaran: ");
        double pengeluaran = text.nextDouble();

    CatatanKeuangan catatan =
            new CatatanKeuangan(nama, pemasukkan, pengeluaran);

        catatan.laporan();

        double hasilPersentase = catatan.hitungPersentase(pengeluaran, pemasukkan);
        
        System.out.println("Persentase Pengeluaran terhadap Pemasukan: " + hasilPersentase + "%");

        text.close();
    }
}
