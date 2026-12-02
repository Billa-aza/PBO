import java.util.Scanner;

class Employee {
    int salary = 8000000;

    void tampilkanGaji() {
        System.out.println("Gaji: Rp" + salary);
    }
}

class Lecturer extends Employee {
    int benefits = 5000000;
}

class Manager extends Employee {
    int bonus = 3000000;
}

public class MainEmployee {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Lecturer dosen = new Lecturer();
        Manager manager = new Manager();

        System.out.println("=== LECTURER ===");
        System.out.print("Masukkan Gaji: ");
        dosen.salary = input.nextInt();

        System.out.print("Masukkan Tunjangan: ");
        dosen.benefits = input.nextInt();

        dosen.tampilkanGaji();
        System.out.println("Tunjangan: Rp" + dosen.benefits);

        System.out.println("\n=== MANAGER ===");
        System.out.print("Masukkan Gaji: ");
        manager.salary = input.nextInt();

        System.out.print("Masukkan Bonus: ");
        manager.bonus = input.nextInt();

        manager.tampilkanGaji();
        System.out.println("Bonus: Rp" + manager.bonus);

        input.close();
    }
}
