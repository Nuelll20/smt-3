import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class DuaForm {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormInput().setVisible(true));
    }
}
class FormInput extends JFrame{
    private final JTextField tfNama = new JTextField(20);
    private final JTextField tfNim = new JTextField(20);
    private final JButton btnOk = new JButton("OK");

    FormInput(){
        super("Form 1 - input");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350,180);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        
        c.gridx = 0; c.gridy = 0; p.add(new JLabel("Nama: "), c);
        c.gridx = 1; c.gridy = 0; p.add(tfNama, c);

        c.gridx = 0; c.gridy = 1; p.add(new JLabel("NIM: "), c);
        c.gridx = 1; c.gridy = 1; p.add(tfNim, c);

        c.gridx = 1; c.gridy = 2; c.anchor = GridBagConstraints.EAST;
        p.add(btnOk, c);

        setContentPane(p);

        btnOk.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e){
                String nama = tfNama.getText().trim();
                String nim = tfNim.getText().trim();

                if(nama.isEmpty() || nim.isEmpty()){
                    JOptionPane.showMessageDialog(FormInput.this, "Nama dan NIM wajib diisi", "Validasi", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                FormOutput out = new FormOutput(nama, nim);
                out.setVisible(true);
            }
        });
    }
}

class FormOutput extends JFrame{
    FormOutput (String nama, String nim){
        super("Form 2 - Data");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);

        JTextArea ta = new JTextArea();
        ta.setEditable(false);
        ta.setFont(new Font("Monospaced", Font.PLAIN, 16));
        ta.setText(nama + "\n" + nim);

        setContentPane(new JScrollPane(ta));
    }
}