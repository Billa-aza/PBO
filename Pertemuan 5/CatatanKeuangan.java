// CLASS: cetakan untuk membuat objek transaksi
public class CatatanKeuangan {

    // ATRIBUT: data yang dimiliki setiap transaksi
    // private berarti atribut hanya bisa diakses langsung dari class ini
    private String tanggal;
    private String nama;
    private String jenis;
    private String kategori;
    private double nominal;

    // CONSTRUCTOR: mengisi nilai awal ketika objek dibuat
    public CatatanKeuangan(String tanggal, String nama,
            String jenis, String kategori, double nominal) {

        this.tanggal = tanggal;
        this.nama = nama;
        this.jenis = jenis;
        this.kategori = kategori;
        this.nominal = nominal;
    }

    // GETTER: mengambil nilai atribut tanggal
    public String getTanggal() {
        return tanggal;
    }

    // GETTER: mengambil nilai atribut nama
    public String getNama() {
        return nama;
    }

    // GETTER: mengambil nilai atribut jenis
    public String getJenis() {
        return jenis;
    }

    // GETTER: mengambil nilai atribut kategori
    public String getKategori() {
        return kategori;
    }

    // GETTER: mengambil nilai atribut nominal
    public double getNominal() {
        return nominal;
    }

    // SETTER: mengubah nilai atribut tanggal
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    // SETTER: mengubah nilai atribut nama
    public void setNama(String nama) {
        this.nama = nama;
    }

    // SETTER: mengubah nilai atribut jenis
    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    // SETTER: mengubah nilai atribut kategori
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // SETTER: mengubah nilai atribut nominal
    public void setNominal(double nominal) {
        this.nominal = nominal;
    }
}