// Subclass Pemasukan
class Pemasukan extends CatatanKeuangan {
    public Pemasukan(String tanggal, String nama,
            String kategori, double nominal) {
        super(tanggal, nama, "Pemasukan", kategori, nominal);
    }
}