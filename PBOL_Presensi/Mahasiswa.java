import java.util.Arrays;

public class Mahasiswa {
    private String namaLengkap;
    private String nomorIndukMahasiswa;
    private String[] statusKehadiran;

    // Konstruktor: set identitas, alokasikan array status kehadiran sesuai jumlah
    // pertemuan awal
    public Mahasiswa(String namaLengkap, String nomorIndukMahasiswa, int jumlahPertemuan) {
        this.namaLengkap = namaLengkap;
        this.nomorIndukMahasiswa = nomorIndukMahasiswa;
        this.statusKehadiran = new String[Math.max(1, jumlahPertemuan)];
        Arrays.fill(this.statusKehadiran, ""); // awalnya kosong semua
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getNomorIndukMahasiswa() {
        return nomorIndukMahasiswa;
    }

    public void setNomorIndukMahasiswa(String nomorIndukMahasiswa) {
        this.nomorIndukMahasiswa = nomorIndukMahasiswa;
    }

    public String[] getStatusKehadiran() {
        return statusKehadiran;
    }

    // Ambil status pada pertemuan ke-X (indeks mulai 0)
    public String getStatusPadaPertemuan(int indeks) {
        return statusKehadiran[indeks];
    }

    // Set status pada pertemuan ke-X
    public void setStatusPadaPertemuan(int indeks, String status) {
        statusKehadiran[indeks] = status;
    }

    // Jika jumlah pertemuan diganti (naik/turun), sesuaikan panjang array tanpa
    // menghapus data lama.
    public void setJumlahPertemuan(int jumlahBaru) {
        String[] baru = new String[Math.max(1, jumlahBaru)];
        for (int i = 0; i < baru.length; i++) {
            baru[i] = (i < statusKehadiran.length) ? statusKehadiran[i] : "";
        }
        statusKehadiran = baru;
    }
}
