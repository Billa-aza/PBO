// Subclass Pengeluaran
class Pengeluaran extends CatatanKeuangan {
    public Pengeluaran(String tanggal, String nama,
            String kategori, double nominal) {
        super(tanggal, nama, "Pengeluaran", kategori, nominal);
    }
}