import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Form2 extends JFrame {
    private final JTextField tfNama = new JTextField(20);
    private final JTextField tfNim = new JTextField(20);
    private final JRadioButton lakilaki = new JRadioButton("L");
    private final JRadioButton perempuan = new JRadioButton("P");

    public Form2() {
        super("No. 2 - Form Mahasiswa");

        // Panel Kiri (halaman utama)

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new EmptyBorder(16, 16, 16, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        // nama
        c.gridx = 0;
        c.gridy = 0;
        form.add(new JLabel("Nama"), c);
        c.gridx = 1;
        form.add(tfNama, c);

        // nim
        c.gridx = 0;
        c.gridy = 1;
        form.add(new JLabel("NIM"), c);
        c.gridx = 1;
        form.add(tfNim, c);

        // jenis kelamin
        c.gridx = 0;
        c.gridy = 2;
        form.add(new JLabel("Jenis Kelamin"), c);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        ButtonGroup bg = new ButtonGroup();
        bg.add(lakilaki);
        bg.add(perempuan);
        genderPanel.add(lakilaki);
        genderPanel.add(perempuan);
        c.gridx = 1;
        form.add(genderPanel, c);

        // tombol ok
        JButton btnOk = new JButton("OK");
        btnOk.addActionListener(this::tampilkanHasil);
        c.gridx = 1;
        c.gridy = 3;
        c.anchor = GridBagConstraints.EAST;
        form.add(btnOk, c);

        // frame
        setContentPane(form);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void tampilkanHasil(ActionEvent e) {
        String nama = tfNama.getText().trim();
        String nim = tfNim.getText().trim();
        String jk = lakilaki.isSelected() ? "L" : perempuan.isSelected() ? "P" : "";

        // validasi
        if (nama.isEmpty() || nim.isEmpty() || jk.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lengkapi Nama, NIM, dan Jenis kelamin (L / P).",
                    "Data belum lengkap", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // panel hasil
        JDialog dialog = new JDialog(this, "Hasil", true);
        JPanel panelHasil = new JPanel(new GridBagLayout());
        panelHasil.setBorder(new EmptyBorder(16, 16, 16, 16));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        // hasil nama, nim, jenis kelamin
        g.gridx = 0;
        g.gridy = 0;
        panelHasil.add(new JLabel("Nama"), g);
        g.gridx = 1;
        panelHasil.add(new JLabel(": " + nama), g);

        g.gridx = 0;
        g.gridy = 1;
        panelHasil.add(new JLabel("NIM"), g);
        g.gridx = 1;
        panelHasil.add(new JLabel(": " + nim), g);

        g.gridx = 0;
        g.gridy = 2;
        panelHasil.add(new JLabel("Jenis"), g);
        g.gridx = 1;
        panelHasil.add(new JLabel(": " + jk), g);

        // tombol tutup

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(ev -> dialog.dispose());
        g.gridx = 1;
        g.gridy = 3;
        g.anchor = GridBagConstraints.EAST;
        panelHasil.add(btnTutup, g);

        dialog.setContentPane(panelHasil);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Form2().setVisible(true));
    }
}
