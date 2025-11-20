

import java.util.Scanner;

public class soal8 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread yang ingin dibuat: ");
        int jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            kelastreadanak t = new kelastreadanak(i);
            t.start();
        }

        System.out.println("Thread utama selesai menjalankan perintah.");
    }
}
