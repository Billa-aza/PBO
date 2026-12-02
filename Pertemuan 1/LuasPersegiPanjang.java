public class LuasPersegiPanjang {
    static double hitungLuas(double panjang, double lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        double panjang = 16;
        double lebar = 5;

        double luas = hitungLuas(panjang, lebar);

        System.out.println("Panjang = " + panjang + ", Lebar = " + lebar);
        System.out.println("Luas Persegi Panjang = " + luas);
    }
}