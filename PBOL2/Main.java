import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        Presensi presensi = new Presensi();

        // Data awal
        MataKuliah mk1 = new MataKuliah("Dr. Alb Agung", "PBOL");
        MataKuliah mk2 = new MataKuliah("J.B Wawan, Msc", "SDNL");

        Mahasiswa m1 = new Mahasiswa("Michael Angelo", "245314003");
        Mahasiswa m2 = new Mahasiswa("Carolus Kengki", "245314006");

        mk1.inputMhs(m1);
        mk1.inputMhs(m2);

        mk2.inputMhs(m1);
        mk2.inputMhs(m2);

        presensi.tambahMk(mk1);
        presensi.tambahMk(mk2);

        int pilihan;
        do {
            System.out.println("\n=== MENU PRESENSI ===");
            System.out.println("1. Lihat Daftar Mata Kuliah");
            System.out.println("2. Input Presensi Mahasiswa");
            System.out.println("3. Tampilkan Presensi Mahasiswa");
            System.out.println("4. Simpan data ke file");
            System.out.println("5. Baca data ke file");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scn.nextInt();

            switch (pilihan) {
                case 1:
                    presensi.tampilMk();
                    break;

                case 2:
                    presensi.tampilMk();
                    System.out.print("\nPilih Matakuliah: ");
                    int pilihMk = scn.nextInt() - 1;

                    if (pilihMk >= 0 && pilihMk < presensi.getJumlahMk()) {
                        MataKuliah mkPilih = presensi.getNamaMk()[pilihMk];

                        // Tampilkan daftar mahasiswa
                        System.out.println("\nDaftar Mahasiswa:");
                        for (int i = 0; i < mkPilih.getJumlahMhs(); i++) {
                            Mahasiswa m = mkPilih.getNamaMhs()[i];
                            System.out.println((i + 1) + ". " + m.getNama() + " (" + m.getNIM() + ")");
                        }

                        System.out.print("Pilih Mahasiswa: ");
                        int pilihMhs = scn.nextInt() - 1;

                        if (pilihMhs >= 0 && pilihMhs < mkPilih.getJumlahMhs()) {
                            char[] presensiBaru = new char[7];
                            for (int i = 0; i < presensiBaru.length; i++) {
                                System.out.print("Hari ke-" + (i + 1) + "(H / T): ");
                                presensiBaru[i] = scn.next().toUpperCase().charAt(0);
                            }
                            mkPilih.getNamaMhs()[pilihMhs].setPresensi(presensiBaru);
                        } else {
                            System.out.println("Mahasiswa tidak ditemukan.");
                        }
                    } else {
                        System.out.println("Matakuliah tidak valid.");
                    }
                    break;

                case 3:
                    presensi.tampilMk();
                    System.out.print("\nPilih Matakuliah: ");
                    int pilihMk2 = scn.nextInt() - 1;

                    if (pilihMk2 >= 0 && pilihMk2 < presensi.getJumlahMk()) {
                        MataKuliah mkPilih2 = presensi.getNamaMk()[pilihMk2];

                        System.out.println("\nDaftar Mahasiswa:");
                        for (int i = 0; i < mkPilih2.getJumlahMhs(); i++) {
                            Mahasiswa m = mkPilih2.getNamaMhs()[i];
                            System.out.println((i + 1) + ". " + m.getNama() + " (" + m.getNIM() + ")");
                        }

                        System.out.print("Pilih Mahasiswa untuk lihat presensi: ");
                        int pilihMhs2 = scn.nextInt() - 1;

                        if (pilihMhs2 >= 0 && pilihMhs2 < mkPilih2.getJumlahMhs()) {
                            mkPilih2.getNamaMhs()[pilihMhs2].tampilkanPresensiMhs();
                        } else {
                            System.out.println("Mahasiswa tidak ditemukan.");
                        }
                    } else {
                        System.out.println("Matakuliah tidak valid.");
                    }
                    break;

                case 4:
                    presensi.tampilMk();
                    System.out.print("Pilih matkul yang ingin disimpan ke file txt: ");
                    int pilih = scn.nextInt() - 1;
                    scn.nextLine();

                    if (pilih >= 0 && pilih < presensi.getJumlahMk()) {
                        presensi.getNamaMk()[pilih].simpanTxtMatkul();
                    } else {
                        System.out.println("Matakuliah yang dipilih tidak ada!");
                    }
                    break;

                case 5:
                    System.out.println("\n===Pilih file yang ingin dibaca===");
                    System.out.println("1. PBOL.txt");
                    System.out.println("2. SDNL.txt");
                    System.out.print("Pilihan: ");
                    int pilihFile = scn.nextInt();
                    scn.nextLine();

                    String fileName = "";
                    if (pilihFile == 1) {
                        fileName = "PBOL.txt";
                    } else if (pilihFile == 2) {
                        fileName = "SDNL.txt";
                    } else {
                        System.out.println("Pilihan tidak valid");
                        break;
                    }
                    MataKuliah.bacaTxt(fileName);
                    break;

                case 6:
                    System.out.println("Program selesai. Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak ada, coba lagi!");
            }

        } while (pilihan != 6);
        scn.close();
    }
}