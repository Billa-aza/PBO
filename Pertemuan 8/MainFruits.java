import java.util.Scanner;

class Fruits {
    String warna;

    void tampilkanWarna() {
        System.out.println("Warna: " + warna);
    }
}

class Apple extends Fruits {
    void jenis() {
        System.out.println("Memiliki tekstur padat");
    }
}

class Banana extends Fruits {
    void jenis() {
        System.out.println("Memiliki tekstur lembut");
    }
}

class Orange extends Fruits {
    void jenis() {
        System.out.println("Memiliki rasa asam dan manis");
    }
}

public class MainFruits {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Apple apel = new Apple();
        Banana pisang = new Banana();
        Orange jeruk = new Orange();

        System.out.print("Masukkan warna apel: ");
        apel.warna = input.nextLine();

        System.out.print("Masukkan warna pisang: ");
        pisang.warna = input.nextLine();

        System.out.print("Masukkan warna jeruk: ");
        jeruk.warna = input.nextLine();

        System.out.println("\n===== DATA BUAH APEL =====");
        apel.tampilkanWarna();
        apel.jenis();

        System.out.println("\n===== DATA BUAH PISANG =====");
        pisang.tampilkanWarna();
        pisang.jenis();

        System.out.println("\n===== DATA BUAH JERUK =====");
        jeruk.tampilkanWarna();
        jeruk.jenis();

        input.close();
    }
}
