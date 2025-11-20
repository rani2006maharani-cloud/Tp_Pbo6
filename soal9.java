
public class soal9 {
    public static void main(String[] args) {

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Menggunakan for biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.println("Index " + i + " = " + age[i]);
        }

        System.out.println("\nMenggunakan for-each:");
        for (int nilai : age) {
            System.out.println("Nilai = " + nilai);
        }
    }
}
