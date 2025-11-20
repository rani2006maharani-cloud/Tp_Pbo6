
import java.util.Scanner;
public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("\nMasukkan nilai elemen:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = input.nextInt();
        }

        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                idxMax = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                idxMin = i;
            }
        }

        System.out.println("\nNilai terbesar: " + max + " pada indeks " + idxMax);
        System.out.println("Nilai terkecil: " + min + " pada indeks " + idxMin);

        int total = 0;
        for (int x : arr) {
            total += x;
        }
        double rata = (double) total / n;

        System.out.println("\nTotal seluruh elemen: " + total);
        System.out.println("Nilai rata-rata: " + rata);

        int sumGanjil = 0;
        for (int i = 1; i < n; i += 2) {
            sumGanjil += arr[i];
        }
        System.out.println("\nJumlah elemen berindeks ganjil: " + sumGanjil);

        int sumGenap = 0;
        for (int i = 0; i < n; i += 2) {
            sumGenap += arr[i];
        }
        System.out.println("Jumlah elemen berindeks genap: " + sumGenap);

        int cek = sumGanjil + sumGenap;

        System.out.print("\nHasil penjumlahan (ganjil/genap): ");
        if (cek % 2 == 0) {
            System.out.println("GENAP");
        } else {
            System.out.println("GANJIL");
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.print("\nArray setelah diurutkan: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

    
    }
}
