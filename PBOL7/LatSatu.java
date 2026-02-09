import java.util.InputMismatchException;
import java.util.Scanner;
public class LatSatu {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int waktu = 0;

        try {
            System.out.print("Masukkan Jarak Perjalanan Anda (KM): ");
            int jarak = scn.nextInt();
            System.out.print("Masukkan kecepatan kendaraan anda (km/jam): ");
            int kecepatan = scn.nextInt();
            waktu = jarak/kecepatan;
        } catch (InputMismatchException e) {
            System.out.println("Maaf terjadi kesalahan input");
        }catch (ArithmeticException e){
            System.out.println("Maaf terjadi kesalahan proses perhitungan");
        }finally{
            System.out.println("Waktu yang anda butuhkan adalah: "+waktu+ " jam");
        }
        System.out.println("Terima kasih.......");
    }
}
