
import java.util.Arrays;
public class soal1 {
    public static void main(String[] args) {
        int[] angka1 = {10, 20, 30, 40};


        int[] angka2 = new int[5];
        angka2[0] = 7;
        angka2[1] = 8;
        angka2[2] = 9;
        angka2[3] = 10;
        angka2[4] = 11;


        int angka3[] = new int[]{100, 200, 300};
        
      
        System.out.print("Angka 1 = ");
        for(int i = 0; i < angka1.length; i++){
            System.out.print(angka1[i] + " ");
        }

        System.out.println();

       
        System.out.print("Angka 2 = ");
        for(int i = 0; i < angka2.length; i++){
            System.out.print(angka2[i] + " ");
        }

        System.out.println();

       
        System.out.print("Angka 3 = ");
        for(int i = 0; i < angka3.length; i++){
            System.out.print(angka3[i] + " ");
        }

    }
}
