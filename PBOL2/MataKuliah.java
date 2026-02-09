import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class MataKuliah {
    private String namaMatkul;
    private String namaDosen;
    private Mahasiswa[] namaMhs = new Mahasiswa[2];
    private int jumlahMhs = 0;

    // Constructor
    public MataKuliah(String namaDosen, String namaMatkul){
        this.namaDosen = namaDosen;
        this.namaMatkul = namaMatkul;
    }

    // Getter & Setter
    public String getNamaMatkul() {
        return namaMatkul;
    }

    public void setNamaMatkul(String namaMatkul) {
        this.namaMatkul = namaMatkul;
    }

    public String getNamaDosen() {
        return namaDosen;
    }

    public void setNamaDosen(String namaDosen) {
        this.namaDosen = namaDosen;
    }

    public Mahasiswa[] getNamaMhs() {
        return namaMhs;
    }

    public void setNamaMhs(Mahasiswa[] namaMhs) {
        this.namaMhs = namaMhs;
    }

    public int getJumlahMhs() {
        return jumlahMhs;
    }

    public void setJumlahMhs(int jumlahMhs) {
        this.jumlahMhs = jumlahMhs;
    }

    // Method input mahasiswa (copy supaya presensi tiap matkul beda)
    public void inputMhs(Mahasiswa m){
        if(jumlahMhs < namaMhs.length){
            namaMhs[jumlahMhs] = new Mahasiswa(m.getNama(), m.getNIM());
            jumlahMhs++;    
        }
    }

    // Menampilkan tabel presensi mahasiswa
    public void tampilMhs(){
        System.out.printf("%-20s %-12s", "Nama", "NIM");
        for(int i = 1; i <= namaMhs[0].getPresensi().length; i++){
            System.out.printf("H%-2d", i);
        }
        System.out.println("| Kehadiran%");
        for (int i = 0; i < jumlahMhs; i++) {
            namaMhs[i].tampilkanPresensiMhs();
        }
    }

    // Simpan ke file txt
    public void simpanTxtMatkul(){
        String fileName = namaMatkul + ".txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))){
            bw.write("Nama Matakuliah: "+namaMatkul); bw.newLine();
            bw.write("Dosen          : "+namaDosen); bw.newLine();
            bw.write("Mahasiswa:"); bw.newLine();

            bw.write(String.format("%-20s %-12s", "Nama", "NIM"));
            for (int i = 1; i <= namaMhs[0].getPresensi().length; i++) {
                bw.write(String.format("H%-3d", i));
            }
            bw.write("| Kehadiran%"); bw.newLine();

            for (int j = 0; j < jumlahMhs; j++) {
                Mahasiswa m = namaMhs[j];
                bw.write(String.format("%-20s %-12s", m.getNama(), m.getNIM()));
                for (char c : m.getPresensi()){
                    bw.write(String.format("%-3s", (c == 0 ? "T" : c)));
                }
                bw.write("| "+ String.format("%.2f", m.getPersentaseHadir())+ "%");
                bw.newLine();
            }

            System.out.println("Data berhasil disimpan ke file! "+fileName);
        } catch (Exception e) {
            System.out.println("Gagal simpan file "+fileName + ": " + e.getMessage());
        }
    }

    // Baca isi file txt
    public static void bacaTxt (String fileName){
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("\nData berhasil membaca file "+fileName);
        } catch (Exception e) {
            System.out.println("Gagal membaca file "+fileName+ ": " +e.getMessage());
        }
    }
}
