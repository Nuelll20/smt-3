import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
public class Form3 extends JFrame{
    private static final int H1 = 3000;
    private static final int H2 = 5000;
    private static final int H3 = 7000;
    
    private final JTextField tfNama = new JTextField(20);
    private final JSpinner spinBrg1 = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
    private final JSpinner spinBrg2 = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
    private final JSpinner spinBrg3 = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));

    public Form3(){
        super("Input Barang");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new EmptyBorder(16, 16, 16, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        //nama
        c.gridx = 0; c.gridy = 0; form.add(new JLabel("Nama"), c);
        c.gridx = 1; form.add(tfNama, c);

        //barang 1
        c.gridx = 0; c.gridy = 1; form.add(new JLabel("Barang 1"), c);
        JPanel p1 = kolomHarga(spinBrg1, H1);
        c.gridx = 1; form.add(p1, c);

        //barang 2
        c.gridx = 0; c.gridy = 2; form.add(new JLabel("Barang 2"), c);
        JPanel p2 = kolomHarga(spinBrg2, H2);
        c.gridx = 1; form.add(p2, c);

        c.gridx = 0; c.gridy = 3; form.add(new JLabel("Barang 3"), c);
        JPanel p3 = kolomHarga(spinBrg3, H3);
        c.gridx = 1; form.add(p3, c);

        //tombol
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton btnHitung = new JButton("Hitung");
        btnHitung.addActionListener(this::tampilkanHasil);
        actions.add(btnHitung);
        c.gridx = 1; c.gridy = 4; form.add(actions, c);

        setContentPane(form);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel kolomHarga(JSpinner spinnerQty, int harga){
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.add(new JLabel("Jumlah: "));
        spinnerQty.setPreferredSize(new Dimension(70, spinnerQty.getPreferredSize().height));
        p.add(spinnerQty);
        p.add(new JLabel(" "+harga));
        return p;
    }

    private void tampilkanHasil(ActionEvent e){
        String nama = tfNama.getText().trim();
        int q1 = (Integer) spinBrg1.getValue();
        int q2 = (Integer) spinBrg2.getValue();
        int q3 = (Integer) spinBrg3.getValue();

        int sub1 = q1 * H1;
        int sub2 = q2 * H2;
        int sub3 = q3 * H3;
        int Total = sub1 + sub2 + sub3;

        //panel kedual
        JDialog dialog = new JDialog(this, "Ringkasan Barang", true);
        JPanel out = new JPanel(new GridBagLayout());
        out.setBorder(new EmptyBorder(16, 16, 16, 16));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        int row = 0;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Nama"), g);
        g.gridx = 1; out.add(new JLabel(": " + (nama.isEmpty() ? "-": nama)), g);

        row++;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Barang 1"), g);
        g.gridx = 1; out.add(new JLabel(": "+ q1 + " x "+ H1 + " = "+ sub1), g);

        row++;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Barang 2"), g);
        g.gridx = 1; out.add(new JLabel(": "+ q2 + " x "+ H2 + " = "+ sub2), g);

        row++;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Barang 3"), g);
        g.gridx = 1; out.add(new JLabel(": "+ q3 + " x "+ H3 + " = "+ sub3), g);

        row++;
        g.gridx = 0; g.gridy = row; out.add(new JLabel("Total"), g);
        g.gridx = 1; out.add(new JLabel(": "+ Total), g);

        JButton close = new JButton("Tutup");
        close.addActionListener(ev -> dialog.dispose());
        row++;
        g.gridx = 1; g.gridy = row; g.anchor = GridBagConstraints.EAST;
        out.add(close, g);

        dialog.setContentPane(out);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Form3().setVisible(true));
    }
}
