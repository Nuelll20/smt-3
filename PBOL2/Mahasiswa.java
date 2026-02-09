public class Mahasiswa {
    private String nama;
    private String NIM;
    private char[] Presensi;

    // Constructor
    public Mahasiswa(String nama, String NIM){
        this.nama = nama;
        this.NIM = NIM;
        this.Presensi = new char[7]; // default 7 pertemuan
    }

    // Getter & Setter untuk nama
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter & Setter untuk NIM
    public String getNIM() {
        return NIM;
    }

    public void setNIM(String NIM) {
        this.NIM = NIM;
    }

    // Getter & Setter untuk Presensi
    public char[] getPresensi() {
        return Presensi;
    }

    public void setPresensi(char[] presensi){
        for(int i = 0; i < Presensi.length && i < presensi.length; i++){
            char status = Character.toUpperCase(presensi[i]);
            if(status != 'H' && status != 'T'){
                status = 'T';
            }
            Presensi[i] = status;
        }
    }

    // Method tampilkan presensi mahasiswa
    public void tampilkanPresensiMhs(){
        System.out.printf("%-20s %-12s", nama, NIM);

        for (char c : Presensi) {
            char status = (c == 0 ? 'T' : c);
            System.out.printf("%-3s", status);
        }
        System.out.println(" | Kehadiran: " + String.format("%.2f", getPersentaseHadir()) + "%");
    }

    // Method hitung persentase hadir
    public double getPersentaseHadir(){
        int hadir = 0;
        for (char c : Presensi){
            if (c == 'H') hadir++;
        }
        return (hadir * 100.0 / Presensi.length);
    }
}
