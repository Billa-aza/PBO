import java.util.Scanner;

public class volumeKerucut {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);

        System.out.print("Masukkan jari-jari: ");
        double r = text.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double t = text.nextDouble();

        double volumeKerucut = (Math.PI * Math.pow (r,2) * t ) /3;

        System.out.println("Volume Kerucut: " + volumeKerucut);

        text.close();
        }
    }
  