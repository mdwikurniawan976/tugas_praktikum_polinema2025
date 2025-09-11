import java.util.Scanner;
public class Tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int harga = 10000, x;
        double liter, biaya;

        System.out.print("Masukkan jarak perjalanan (km) : ");
        x = sc.nextInt();

        liter = (double) x / 2;
        biaya = liter * harga;
        System.out.println("Biaya bensin yang diperlukan untuk perjalanan tersebut adalah : " + (int) biaya);
    }
}
