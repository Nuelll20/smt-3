public class Dosen {
    private String namaDosen;
    private String nomorIndukPegawai; // NIP (dipakai sebagai kode login dosen)

    // Konstruktor: isi nama dan NIP
    public Dosen(String namaDosen, String nomorIndukPegawai) {
        this.namaDosen = namaDosen;
        this.nomorIndukPegawai = nomorIndukPegawai;
    }

    public String getNamaDosen() {
        return namaDosen;
    }

    public void setNamaDosen(String namaDosen) {
        this.namaDosen = namaDosen;
    }

    public String getNomorIndukPegawai() {
        return nomorIndukPegawai;
    }

    public void setNomorIndukPegawai(String nomorIndukPegawai) {
        this.nomorIndukPegawai = nomorIndukPegawai;
    }

    @Override
    public String toString() {
        // Saat objek ditampilkan yang terlihat nama dosennya
        return namaDosen;
    }
}
