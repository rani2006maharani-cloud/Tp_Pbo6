

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah = 0;

        try {
            System.out.print("Masukkan jumlah bilangan: ");
            jumlah = input.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error! Input harus berupa angka.");
            return;
        }

        int[] data = new int[jumlah];

        System.out.println("\n--- Input Bilangan ---");

        for (int i = 0; i < jumlah; i++) {
            try {
                System.out.print("Bilangan ke-" + (i + 1) + ": ");
                data[i] = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error! Input harus angka. Program dihentikan.");
                return;
            }
        }

        int total = 0;
        for (int x : data) {
            total += x;
        }

        double rata = (double) total / jumlah;

        System.out.println("\nNilai rata-rata adalah: " + rata);
    }
}
