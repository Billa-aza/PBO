public class CatatanKeuangan {
    private String tanggal;
    private String nama;
    private String jenis;
    private String kategori;
    private double nominal;

    public CatatanKeuangan(String tanggal, String nama,
            String jenis, String kategori, double nominal) {
        this.tanggal = tanggal;
        this.nama = nama;
        this.jenis = jenis;
        this.kategori = kategori;
        this.nominal = nominal;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        this.nominal = nominal;
    }
}