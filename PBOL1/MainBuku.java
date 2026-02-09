public class MainBuku {
    public static void main(String[] args) {
        Buku[]rak = new Buku[2];
        rak[0] = new Buku();
        rak[0].judul = "Laskar Pelangi";
        rak[0].penulis = "Andrea Hirata";

        rak[1] = new Buku();
        rak[1].judul = "Filosofi Teras";
        rak[1].penulis = "Henry Manampiring";

        //Passing object ke method
        Perpustakaan p = new Perpustakaan();
        for(Buku b: rak){
            p.tampilkanBuku(b);
        }
    }
}
