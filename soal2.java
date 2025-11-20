
import java.util.Scanner;

class kelastreadanak extends Thread {
    private int nomor;

    public kelastreadanak(int nomor) {
        this.nomor = nomor;
    }

    @Override
    public void run() {
        System.out.println("Thread ke-" + nomor + " sedang berjalan...");
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            System.out.println("Error pada thread " + nomor);
        }
    }
}
