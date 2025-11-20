
import java.util.Scanner;

public class sola5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();

        System.out.print("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();

        int[][] matriks = new int[baris][kolom];

        System.out.println("\n--- Input Elemen Matriks ---");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Matriks[" + i + "][" + j + "] = ");
                matriks[i][j] = input.nextInt();
            }
        }

        int total = 0;
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                total += matriks[i][j];
            }
        }

        System.out.println("\nTotal penjumlahan matriks = " + total);
    }
}
