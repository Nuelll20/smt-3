import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Presensi_GUI extends JFrame {
    // --- Konfigurasi awal ---
    private int jumlahPertemuan = 7;
    private final java.util.List<Mahasiswa> daftarMahasiswa = new java.util.ArrayList<>();
    private final java.util.List<MataKuliah> daftarMataKuliah = MataKuliah.dataDummy();

    // modeDosen = true dosen bisa edit semua baris; false mahasiswa hanya bisa
    // edit barisnya sendiri
    private boolean modeDosen = false;
    // Menandai baris mahasiswa yang sedang login (berdasarkan 3 digit akhir NIM)
    private Integer barisMahasiswaAktif = null;

    // --- Komponen GUI ---
    private final JComboBox<MataKuliah> pilihanMataKuliah = new JComboBox<>();
    private final JTextField bidangNamaDosen = new JTextField(22);

    private final JTextField bidangNamaMahasiswa = new JTextField(18);
    private final JTextField bidangNomorIndukMahasiswa = new JTextField(14);
    private final JSpinner pemilihJumlahPertemuan = new JSpinner(new SpinnerNumberModel(jumlahPertemuan, 1, 32, 1));
    private final JButton tombolTambahMahasiswa = new JButton("Tambah Mahasiswa");

    private final JButton tombolHapusBaris = new JButton("Hapus Baris");
    private final JButton tombolSimpan = new JButton("Simpan TXT");
    private final JButton tombolMuat = new JButton("Muat TXT");
    private final JButton tombolKeluar = new JButton("Keluar");

    private final JButton tombolMasuk = new JButton("Masuk");
    private final JButton tombolKeluarAkun = new JButton("Keluar Akun");
    private final JLabel labelStatusMasuk = new JLabel("Belum masuk");

    private final JTable tabel = new JTable();
    private final ModelTabel modelTabel = new ModelTabel();
    private final JScrollPane gulir = new JScrollPane(tabel);

    private final String[] opsiStatus; 

    // Konstruktor: atur GUI awal, listener, dan data awal mahasiswa
    public Presensi_GUI() {
        super("Aplikasi Presensi Mahasiswa");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(960, 580));
        setSize(1200, 720);
        setExtendedState(getExtendedState() | JFrame.MAXIMIZED_BOTH); // buka fullscreen
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Inisialisasi isi opsi status dari string sumber menggunakan for 
        String sumberOpsi = "Hadir;Izin;Sakit;Absen";
        String[] sementara = sumberOpsi.split(";");
        opsiStatus = new String[sementara.length];
        for (int i = 0; i < sementara.length; i++) {
            opsiStatus[i] = sementara[i];
        }

        // Panel atas: pilih MK, tampilkan dosen pengampu, area login
        JPanel panelAtas = new JPanel(new GridBagLayout());
        panelAtas.setBorder(BorderFactory.createTitledBorder("Mata Kuliah"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0;

        for (int i = 0; i < daftarMataKuliah.size(); i++) {
            pilihanMataKuliah.addItem(daftarMataKuliah.get(i));
        }
        bidangNamaDosen.setEditable(false);

        c.gridx = 0;
        c.gridy = 0;
        panelAtas.add(new JLabel("Mata Kuliah:"), c);
        c.gridx = 1;
        c.weightx = 1;
        panelAtas.add(pilihanMataKuliah, c);
        c.gridx = 2;
        c.weightx = 0;
        panelAtas.add(new JLabel("Dosen Pengampu:"), c);
        c.gridx = 3;
        c.weightx = 1;
        panelAtas.add(bidangNamaDosen, c);

        JPanel panelMasuk = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        panelMasuk.add(tombolMasuk);
        panelMasuk.add(tombolKeluarAkun);
        panelMasuk.add(new JLabel("Status:"));
        panelMasuk.add(labelStatusMasuk);
        c.gridx = 4;
        c.weightx = 0;
        panelAtas.add(panelMasuk, c);

        add(panelAtas, BorderLayout.NORTH);

        // Tabel presensi di tengah: melebar otomatis dan memenuhi tinggi 
        tabel.setModel(modelTabel);
        tabel.setRowHeight(26);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabel.setFillsViewportHeight(true);
        add(gulir, BorderLayout.CENTER);

        // Panel bawah: form tambah mahasiswa dan tombol kontrol
        JPanel panelBawah = new JPanel(new BorderLayout(10, 10));
        JPanel formTambah = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        formTambah.setBorder(BorderFactory.createTitledBorder("Tambah Mahasiswa"));
        formTambah.add(new JLabel("Nama"));
        formTambah.add(bidangNamaMahasiswa);
        formTambah.add(new JLabel("NIM"));
        formTambah.add(bidangNomorIndukMahasiswa);
        formTambah.add(new JLabel("Jumlah Pertemuan"));
        formTambah.add(pemilihJumlahPertemuan);
        formTambah.add(tombolTambahMahasiswa);

        JPanel panelKontrol = new JPanel(new GridLayout(1, 4, 10, 10));
        panelKontrol.add(tombolHapusBaris);
        panelKontrol.add(tombolSimpan);
        panelKontrol.add(tombolMuat);
        panelKontrol.add(tombolKeluar);

        panelBawah.add(formTambah, BorderLayout.CENTER);
        panelBawah.add(panelKontrol, BorderLayout.SOUTH);
        add(panelBawah, BorderLayout.SOUTH);

        // Listener umum
        pilihanMataKuliah.addActionListener(e -> sinkronDosenDariPilihan());
        tombolTambahMahasiswa.addActionListener(e -> tambahMahasiswaBaru());
        tombolHapusBaris.addActionListener(e -> hapusBarisTerpilih());
        tombolSimpan.addActionListener(e -> simpanKeTeks());
        tombolMuat.addActionListener(e -> muatDariTeks());
        tombolKeluar.addActionListener(e -> System.exit(0));

        // Saat jendela di-resize, sesuaikan lebar kolom agar tetap proporsional
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                sesuaikanLebarKolom();
            }
        });

        // Mengubah jumlah pertemuan → update model, reassign editor, sesuaikan kolom
        pemilihJumlahPertemuan.addChangeListener(e -> {
            jumlahPertemuan = (int) pemilihJumlahPertemuan.getValue();
            modelTabel.setJumlahPertemuan(jumlahPertemuan);
            aturEditorStatusKolom();
            for (int i = 0; i < daftarMahasiswa.size(); i++) {
                daftarMahasiswa.get(i).setJumlahPertemuan(jumlahPertemuan);
            }
            modelTabel.fireTableDataChanged();
            sesuaikanLebarKolom();
        });

        // Login/Logout
        tombolMasuk.addActionListener(e -> tampilkanDialogMasuk());
        tombolKeluarAkun.addActionListener(e -> keluarkanAkun());

        // Data awal
        if (pilihanMataKuliah.getItemCount() > 0)
            pilihanMataKuliah.setSelectedIndex(0);
        sinkronDosenDariPilihan();
        muatMahasiswaDummy();
        modelTabel.setJumlahPertemuan(jumlahPertemuan);
        aturEditorStatusKolom();
        sesuaikanLebarKolom();
    }

    // === Login sederhana: pilih peran (Mahasiswa/Dosen) + masukkan kode ===
    // Dosen: NIP (001 PBOL, 002 Aljabar Linear, 003 SDNL) → aplikasi otomatis
    // memilih MK yang benar
    // Mahasiswa: 3 digit akhir NIM → hanya boleh mengubah barisnya sendiri
    private void tampilkanDialogMasuk() {
        JDialog d = new JDialog(this, "Masuk", true);
        d.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;

        JRadioButton rbMahasiswa = new JRadioButton("Mahasiswa", true);
        JRadioButton rbDosen = new JRadioButton("Dosen");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMahasiswa);
        bg.add(rbDosen);

        JTextField tfKode = new JTextField(16);
        JButton btnOk = new JButton("OK");
        JButton btnBatal = new JButton("Batal");

        c.gridx = 0;
        c.gridy = 0;
        d.add(new JLabel("Peran:"), c);
        c.gridx = 1;
        d.add(rbMahasiswa, c);
        c.gridx = 2;
        d.add(rbDosen, c);
        c.gridx = 0;
        c.gridy = 1;
        d.add(new JLabel("Kode Unik:"), c);
        c.gridx = 1;
        c.gridwidth = 2;
        d.add(tfKode, c);
        c.gridwidth = 1;
        c.gridx = 1;
        c.gridy = 2;
        d.add(btnOk, c);
        c.gridx = 2;
        d.add(btnBatal, c);

        btnOk.addActionListener(ev -> {
            String kode = tfKode.getText().trim();
            if (kode.isEmpty()) {
                JOptionPane.showMessageDialog(d, "Masukkan kode.");
                return;
            }

            if (rbDosen.isSelected()) {
                // Cari MK yang NIP dosennya cocok dengan 'kode'
                int indeksMkByNip = -1;
                for (int i = 0; i < daftarMataKuliah.size(); i++) {
                    if (daftarMataKuliah.get(i).getDosenPengampu().getNomorIndukPegawai().equals(kode)) {
                        indeksMkByNip = i;
                        break;
                    }
                }
                if (indeksMkByNip == -1) {
                    JOptionPane.showMessageDialog(d, "NIP tidak dikenal.");
                    return;
                }
                // Paksa pindah ke MK yang sesuai NIP agar dosen hanya mengakses MK miliknya
                pilihanMataKuliah.setSelectedIndex(indeksMkByNip);
                sinkronDosenDariPilihan();

                modeDosen = true;
                barisMahasiswaAktif = null;
                labelStatusMasuk.setText("Dosen (NIP " + kode + ")");
                d.dispose();
            } else {
                // Mahasiswa: cocokkan 3 digit akhir NIM sebagai "kode"
                boolean ditemukan = false;
                for (int r = 0; r < daftarMahasiswa.size(); r++) {
                    String nim = daftarMahasiswa.get(r).getNomorIndukMahasiswa();
                    String suffix = nim.length() >= 3 ? nim.substring(nim.length() - 3) : nim;
                    if (suffix.equals(kode)) {
                        modeDosen = false;
                        barisMahasiswaAktif = r; 
                        labelStatusMasuk.setText("Mahasiswa (" + daftarMahasiswa.get(r).getNamaLengkap() + ")");
                        ditemukan = true;
                        d.dispose();
                        break;
                    }
                }
                if (!ditemukan) {
                    JOptionPane.showMessageDialog(d, "Kode mahasiswa tidak cocok (pakai 3 digit akhir NIM).");
                }
            }
            modelTabel.fireTableDataChanged(); // refresh edit di tabel
        });

        btnBatal.addActionListener(ev -> d.dispose());

        d.pack();
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }

    // Logout: reset mode dan keterangan status
    private void keluarkanAkun() {
        modeDosen = false;
        barisMahasiswaAktif = null;
        labelStatusMasuk.setText("Belum masuk");
        modelTabel.fireTableDataChanged();
    }

    // Sinkronkan field nama dosen saat pilihan MK berubah
    private void sinkronDosenDariPilihan() {
        MataKuliah mk = (MataKuliah) pilihanMataKuliah.getSelectedItem();
        if (mk != null)
            bidangNamaDosen.setText(mk.getDosenPengampu().getNamaDosen());
    }

    // Isi data contoh mahasiswa
    private void muatMahasiswaDummy() {
        daftarMahasiswa.clear();
        String[][] data = {
                { "Michael Angelo", "245314003" },
                { "Carolus Kengki", "245314006" },
                { "Lukas Indra Christiawan", "245314016" },
                { "Paulus Seta", "245314018" },
                { "Alexander William", "245314014" }
        };
        for (int i = 0; i < data.length; i++) {
            daftarMahasiswa.add(new Mahasiswa(data[i][0], data[i][1], jumlahPertemuan));
        }
        modelTabel.fireTableDataChanged();
    }

    // Tambah satu mahasiswa dari form bawah
    private void tambahMahasiswaBaru() {
        String nama = bidangNamaMahasiswa.getText().trim();
        String nim = bidangNomorIndukMahasiswa.getText().trim();
        if (nama.isEmpty() || nim.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan NIM tidak boleh kosong.", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        daftarMahasiswa.add(new Mahasiswa(nama, nim, jumlahPertemuan));
        modelTabel.fireTableRowsInserted(daftarMahasiswa.size() - 1, daftarMahasiswa.size() - 1);
        bidangNamaMahasiswa.setText("");
        bidangNomorIndukMahasiswa.setText("");
    }

    // Hapus baris yang sedang dipilih di tabel
    private void hapusBarisTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang ingin dihapus.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Hapus baris terpilih?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            daftarMahasiswa.remove(baris);
            modelTabel.fireTableRowsDeleted(baris, baris);
        }
    }

    // Tentukan nama file TXT berdasarkan MK + NIP dosennya (per MK punya TXT
    // sendiri)
    private File getBerkasUntuk(MataKuliah mk) {
        if (mk == null)
            return new File("presensi_umum.txt");
        String nama = mk.getNamaMataKuliah() + "_" + mk.getDosenPengampu().getNomorIndukPegawai();
        String slug = nama.toLowerCase().replace(' ', '_').replaceAll("[^a-z0-9_]+", "_"); // sanitasi nama file
        return new File("presensi_" + slug + ".txt");
    }

    // Simpan seluruh data presensi ke TXT sesuai MK yang sedang dipilih
    private void simpanKeTeks() {
        MataKuliah mk = (MataKuliah) pilihanMataKuliah.getSelectedItem();
        File target = getBerkasUntuk(mk);
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(target), "UTF-8"))) {
            if (mk != null) {
                pw.println("#MK;" + aman(mk.getNamaMataKuliah()));
                pw.println("#DOSEN;" + aman(mk.getDosenPengampu().getNamaDosen()));
                pw.println("#NIP;" + aman(mk.getDosenPengampu().getNomorIndukPegawai()));
            }
            pw.println("#PERTEMUAN;" + jumlahPertemuan);

            // Tulis setiap mahasiswa beserta status kehadiran per pertemuan
            for (int r = 0; r < daftarMahasiswa.size(); r++) {
                Mahasiswa m = daftarMahasiswa.get(r);
                StringBuilder sb = new StringBuilder();
                sb.append(aman(m.getNamaLengkap())).append(';').append(aman(m.getNomorIndukMahasiswa()));
                String[] st = m.getStatusKehadiran();
                for (int i = 0; i < jumlahPertemuan; i++) {
                    String isi = (i < st.length && st[i] != null) ? st[i] : "";
                    sb.append(';').append(aman(isi));
                }
                pw.println(sb.toString());
            }
            JOptionPane.showMessageDialog(this, "Data tersimpan: " + target.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage(), "Kesalahan",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Muat data presensi dari TXT milik MK yang sedang dipilih
    private void muatDariTeks() {
        MataKuliah mkDipilih = (MataKuliah) pilihanMataKuliah.getSelectedItem();
        File f = getBerkasUntuk(mkDipilih);
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this,
                    "Berkas untuk mata kuliah ini belum ada:\n" + f.getAbsolutePath());
            return;
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), "UTF-8"))) {
            daftarMahasiswa.clear();
            String baris;
            String namaMk = null, namaDosen = null, nip = null;
            int jmlPert = jumlahPertemuan;

            // Baca baris demi baris dan susun kembali objek-objeknya
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty())
                    continue;
                if (baris.startsWith("#MK;")) {
                    namaMk = pulih(baris.substring(4));
                } else if (baris.startsWith("#DOSEN;")) {
                    namaDosen = pulih(baris.substring(7));
                } else if (baris.startsWith("#NIP;")) {
                    nip = pulih(baris.substring(5));
                } else if (baris.startsWith("#PERTEMUAN;")) {
                    String v = baris.substring(12).trim();
                    try {
                        jmlPert = Integer.parseInt(v);
                    } catch (NumberFormatException ignore) {
                    }
                } else {
                    String[] b = baris.split(";");
                    if (b.length >= 2) {
                        String nama = pulih(b[0]);
                        String nim = pulih(b[1]);
                        Mahasiswa m = new Mahasiswa(nama, nim, jmlPert);
                        for (int i = 0; i < jmlPert && (2 + i) < b.length; i++) {
                            m.setStatusPadaPertemuan(i, pulih(b[2 + i]));
                        }
                        daftarMahasiswa.add(m);
                    }
                }
            }

            // Setelah muat, sinkronkan tampilan atas agar konsisten dengan isi file
            if (namaMk != null) {
                for (int i = 0; i < daftarMataKuliah.size(); i++) {
                    if (daftarMataKuliah.get(i).getNamaMataKuliah().equalsIgnoreCase(namaMk)) {
                        pilihanMataKuliah.setSelectedIndex(i);
                        break;
                    }
                }
            }
            if (namaDosen != null)
                bidangNamaDosen.setText(namaDosen);

            jumlahPertemuan = jmlPert;
            pemilihJumlahPertemuan.setValue(jmlPert);
            modelTabel.setJumlahPertemuan(jmlPert);
            modelTabel.fireTableDataChanged();
            aturEditorStatusKolom();
            sesuaikanLebarKolom();

            JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari:\n" + f.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat: " + ex.getMessage(), "Kesalahan",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Sanitasi teks agar aman ditulis ke file 
    private String aman(String s) {
        return (s == null) ? "" : s.replace(';', ',');
    }

    private String pulih(String s) {
        return s;
    }

    // (Hadir/Izin/Sakit/Absen) untuk kolom pertemuan.
    // Kolom terakhir adalah persentase
    private void aturEditorStatusKolom() {
        for (int kol = 2; kol < modelTabel.getColumnCount() - 1; kol++) {
            TableColumn tc = tabel.getColumnModel().getColumn(kol);
            JComboBox<String> combo = new JComboBox<>();
            for (int i = 0; i < opsiStatus.length; i++)
                combo.addItem(opsiStatus[i]);
            tc.setCellEditor(new DefaultCellEditor(combo));
        }
    }

    // Membagi lebar tabel rata ke semua kolom
    private void sesuaikanLebarKolom() {
        int kolom = modelTabel.getColumnCount();
        if (kolom == 0)
            return;
        int lebarView = gulir.getViewport().getWidth();
        if (lebarView <= 0)
            return;
        int lebarPerKolom = Math.max(90, lebarView / kolom);
        for (int i = 0; i < kolom; i++) {
            TableColumn tcol = tabel.getColumnModel().getColumn(i);
            tcol.setPreferredWidth(lebarPerKolom);
        }
    }

    // Model data untuk JTable: menambahkan kolom Persentase Hadir 
    private class ModelTabel extends AbstractTableModel {
        private final String[] kolomDasar = { "Nama Lengkap", "Nomor Induk Mahasiswa" };
        private int kolomTotal = kolomDasar.length + jumlahPertemuan + 1; // +1 kolom persentase

        // Ketika jumlah pertemuan berubah, ubah struktur kolom tabel 
        public void setJumlahPertemuan(int jml) {
            jumlahPertemuan = Math.max(1, jml);
            kolomTotal = kolomDasar.length + jumlahPertemuan + 1;
            fireTableStructureChanged();
        }

        @Override
        public int getRowCount() {
            return daftarMahasiswa.size();
        }

        @Override
        public int getColumnCount() {
            return kolomTotal;
        }

        @Override
        public String getColumnName(int column) {
            if (column < kolomDasar.length)
                return kolomDasar[column];
            if (column == kolomTotal - 1)
                return "Persentase Hadir";
            int pertemuanKe = column - kolomDasar.length + 1;
            return "Pertemuan " + pertemuanKe;
        }

        // Hanya kolom pertemuan yang bisa diedit; identitas + persentase adalah
        // read-only.
        // edit baris tergantung peran yang login.
        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            if (columnIndex < 2 || columnIndex == getColumnCount() - 1)
                return false;
            if (modeDosen)
                return true; // dosen bebas edit
            return barisMahasiswaAktif != null && rowIndex == barisMahasiswaAktif; // mahasiswa hanya barisnya
        }

        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return String.class;
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Mahasiswa m = daftarMahasiswa.get(rowIndex);
            if (columnIndex == 0)
                return m.getNamaLengkap();
            if (columnIndex == 1)
                return m.getNomorIndukMahasiswa();
            if (columnIndex == getColumnCount() - 1)
                return formatPersen(hitungPersenHadir(m));
            return m.getStatusPadaPertemuan(columnIndex - 2);
        }

        @Override
        public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
            if (columnIndex >= 2 && columnIndex < getColumnCount() - 1) {
                Mahasiswa m = daftarMahasiswa.get(rowIndex);
                m.setStatusPadaPertemuan(columnIndex - 2, String.valueOf(aValue));
                // Setelah status diubah, kolom persentase (paling kanan) refresh
                fireTableCellUpdated(rowIndex, getColumnCount() - 1);
            }
        }

        // Hitung persentase hadir = (jumlah "Hadir" / jumlah pertemuan) * 100
        private double hitungPersenHadir(Mahasiswa m) {
            String[] st = m.getStatusKehadiran();
            int hadir = 0;
            for (int i = 0; i < jumlahPertemuan && i < st.length; i++) {
                if ("Hadir".equalsIgnoreCase(st[i]))
                    hadir++;
            }
            return (jumlahPertemuan == 0) ? 0.0 : (100.0 * hadir / jumlahPertemuan);
        }

        private String formatPersen(double v) {
            return String.format(java.util.Locale.US, "%.0f%%", v);
        }
    }

    // Titik masuk program: tampilkan jendela utama 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Presensi_GUI().setVisible(true));
    }
}
