import java.util.scanner;

public class nilaiMahasiswa {
    private String nimMahasiswa;
    private String namaMahasiswa;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;
    }

    public Mahasiswa (String nimMahasiswa, String namaMahasiswa, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nimMahasiswa = nimMahasiswa;
        this.namaMahasiswa = namaMahasiswa;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

    public String getNimMahasiswa() {
        return nimMahasiswa;
    }

    public String getNamaMahasiswa() {
        return namaMahasiswa;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) 
            nilaiTugas = nilaiTugas;
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <=100)
            nilaiUTS = nilaiUTS;
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100)
            nilaiUAS = nilaiUAS;
    }


