import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LatEmpat extends JFrame{
    private final JTextField tfNoInduk = new JTextField(16);
    private final JTextField tfNama = new JTextField(16);
    private final JComboBox<String> cbStatus = new JComboBox<>(new String[]{"Mahasiswa", "Dosen"});
    private final JButton btnSimpan = new JButton("Simpan");

    public LatEmpat(){
        super("Pendaftaran Seminar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 10, 6, 10);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        //NIM
        c.gridx = 0; c.gridy = 0; c.weightx = 0;add(new JLabel("No Induk"), c);
        c.gridx = 1; c.gridy = 0; c.weightx = 1;add(tfNoInduk, c);

        //nama
        c.gridx = 0; c.gridy = 1; c.weightx = 0;add(new JLabel("Nama"), c);
        c.gridx = 1; c.gridy = 1; c.weightx = 1;add(tfNama, c);

        //status
        c.gridx = 0; c.gridy = 2; c.weightx = 0;add(new JLabel("Status"), c);
        c.gridx = 1; c.gridy = 2; c.weightx = 1;add(cbStatus, c);

        //simpan
        JPanel panelSimpan = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelSimpan.add(btnSimpan);
        c.gridx = 1; c.gridy = 3; c.weightx = 0;add(panelSimpan, c);
        
        //enter simpan
        getRootPane().setDefaultButton(btnSimpan);

        //action tombol
        btnSimpan.addActionListener(this::simpan);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void simpan(ActionEvent e){
        try {
            String status = String.valueOf(cbStatus.getSelectedItem());
            String noInduk = tfNoInduk.getText().trim();
            String nama = tfNama.getText().trim();

            //validasi nama
            if(nama.isEmpty()){
                throw new Exception("Nama tidak boleh kosong");
            }
            //validasi mahasiswa
            if(status.equalsIgnoreCase("Mahasiswa")){
                //nim harus 9
                if(!noInduk.matches("\\d{9}")){
                    throw new Exception("NIM harus 9 digit angka.");
                }
                //tahun angkatan
                String angkatanStr = JOptionPane.showInputDialog(this, "Masukkan tahun angkatan: ", "Tahun Angkatan", 
                JOptionPane.QUESTION_MESSAGE);
                if(angkatanStr == null) return;
                
                int angkatan;
                try {
                    angkatan = Integer.parseInt(angkatanStr.trim());
                } catch (NumberFormatException ex) {
                    throw new NumberFormatException("Input tahun angakatan harus berupa angka.");
                    // TODO: handle exception
                }
                if(angkatan > 2013){
                    throw new Exception("Hanya mahasiswa angkatan 2013 atau sebelumnya yang dapat mendaftar.");
                }
            }else if(status.equalsIgnoreCase("Dosen")){
                //dosen no induk bebas.
                if(noInduk.isEmpty()){
                    throw new Exception("No induk tidak boleh kosong.");
                }
            }else{
                throw new Exception("Status tidak valid. Harap pilih Mahasiswa atau Dosen.");
            }

            JOptionPane.showMessageDialog(this, "Terima Kasih sudah mendaftar seminar.", "Sukses dalam seminar!", 
            JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, nfe.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            // TODO: handle exception
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }finally{
            System.out.println("Program telah selesai");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LatEmpat().setVisible(true));
    }
}