import java.util.Scanner;


public class luasbola {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();

        double luasPermukaan = 4 * Math.PI * r * r;
        
        System.out.println("Luas permukaan bola = " + luasPermukaan);
    }
}