import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Form4 extends JFrame {

    private final JTextField tfNama = new JTextField(22);
    private final JTextField tfNim = new JTextField(22);
    private final JComboBox<String> absen = new JComboBox<>(new String[]{"H", "TH", "I", "S"});
    private final JButton btnOk = new JButton("OK");

    public Form4() {
        super("Form Presensi Mahasiswa");

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(18, 18, 18, 18));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        // Baris 1: Nama
        c.gridx = 0; c.gridy = 0;
        root.add(new JLabel("Nama :"), c);
        c.gridx = 1;
        root.add(tfNama, c);

        // Baris 2: NIM
        c.gridx = 0; c.gridy = 1;
        root.add(new JLabel("NIM :"), c);
        c.gridx = 1;
        root.add(tfNim, c);

        // Baris 3: Presensi
        c.gridx = 0; c.gridy = 2;
        root.add(new JLabel("Presensi :"), c);
        c.gridx = 1;
        absen.setPreferredSize(new Dimension(70, absen.getPreferredSize().height));
        root.add(absen, c);

        // Baris 4: Tombol OK
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        root.add(btnOk, c);

        // Tombol OK menampilkan hasil
        btnOk.addActionListener(e -> tampilkanHasil());

        setContentPane(root);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void tampilkanHasil() {
        String nama = tfNama.getText();
        String nim = tfNim.getText();
        String presensi = (String) absen.getSelectedItem();

        // Form kedua (dialog hasil)
        JDialog dialog = new JDialog(this, "Hasil Presensi", true);
        JPanel out = new JPanel(new GridBagLayout());
        out.setBorder(new EmptyBorder(16, 16, 16, 16));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        int row = 0;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Nama"), g);
        g.gridx = 1; out.add(new JLabel(": " + nama), g);

        row++;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("NIM"), g);
        g.gridx = 1; out.add(new JLabel(": " + nim), g);

        row++;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Presensi"), g);
        g.gridx = 1; out.add(new JLabel(": " + presensi), g);

        // Tombol Tutup
        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(ev -> dialog.dispose());
        row++;
        g.gridx = 0; g.gridy = row; g.gridwidth = 2;
        g.anchor = GridBagConstraints.CENTER;
        out.add(btnTutup, g);

        dialog.setContentPane(out);
        dialog.pack();
        dialog.setMinimumSize(new Dimension(250, 200)); // ukuran minimum agar tidak sempit
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Form4().setVisible(true));
    }
}
