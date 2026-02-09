public class Presensi {
    private MataKuliah[] namaMk = new MataKuliah[2]; // array matkul
    private int jumlahMk; // jumlah matkul yang sudah ditambahkan

    // Getter & Setter
    public MataKuliah[] getNamaMk() {
        return namaMk;
    }

    public void setNamaMk(MataKuliah[] namaMk) {
        this.namaMk = namaMk;
    }

    public int getJumlahMk() {
        return jumlahMk;
    }

    public void setJumlahMk(int jumlahMk) {
        this.jumlahMk = jumlahMk;
    }

    // Method untuk menambah matkul
    public void tambahMk(MataKuliah mk) {
        if (jumlahMk < namaMk.length) {
            namaMk[jumlahMk] = mk;
            jumlahMk++;
        }
    }

    // Method untuk menampilkan daftar matkul
    public void tampilMk() {
        for (int i = 0; i < jumlahMk; i++) {
            System.out.println((i + 1) + ". " + namaMk[i].getNamaMatkul()
                    + " (Dosen: " + namaMk[i].getNamaDosen() + ")");
        }
    }
}
