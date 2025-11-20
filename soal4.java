
import java.util.Scanner;

public class soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();
        input.nextLine(); 

        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];
        String[] status = new String[jumlah];

        System.out.println("\n--- Input Data Mahasiswa ---");
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Nama mahasiswa ke-" + (i + 1) + ": ");
            nama[i] = input.nextLine();

            System.out.print("Nilai: ");
            nilai[i] = input.nextInt();
            input.nextLine();

            if (nilai[i] >= 50) {
                status[i] = "Lulus";
            } else {
                status[i] = "Tidak Lulus";
            }
            System.out.println();
        }

       
        System.out.println("Daftar Nilai Mahasiswa");
        System.out.println("No\tNama\t\tNilai\tStatus");

        for (int i = 0; i < jumlah; i++) {
            System.out.println(
                (i + 1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status[i]
            );
        }
    }
}
