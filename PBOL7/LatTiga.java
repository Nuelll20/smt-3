import java.util.Scanner;

public class LatTiga {
    public static void main(String[] args) {
        LatTiga lat = new LatTiga();

        System.out.println("*** INPUT DATA PELAMAR ***");

        boolean ask = true;

        while (ask) {
            try {
                System.out.print("NIM: ");
                lat.getNim();
                ask = false;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        ask = true;
        System.out.print("Nama: ");
        lat.getNama();

        while (ask) {
            try {
                System.out.print("IPK: ");
                lat.getIpk();
                ask = false;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Terima kasih, data sudah kami simpan....");
    }

    public String getNim() throws Exception{
        Scanner scn = new Scanner (System.in);
        String nim = scn.next();
        if (nim.length() != 9) {
            throw new Exception("Maaf, format NIM anda salah");
        }
        return nim;
    }

    public double getIpk() throws Exception{
        Scanner scn = new Scanner (System.in);
        double ipk = scn.nextDouble();
        if (ipk < 2.75) {
            throw new Exception("Maaf, jumlah SKS anda tidak memenuhi persyaratan");
        }
        if(ipk > 4.00){
            throw new Exception("Maaf, IPK tidak boleh melebihi 4.00");
        }
        return ipk;
    }

    public String getNama(){

        Scanner scn = new Scanner(System.in);
        String nama = scn.next();
        return nama;
    }
}
