import java.awt.Color;
import java.awt.Container;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;

public class InputDataAbsolute extends JFrame {
    private static final int FRAME_WIDTH = 400;
    private static final int FRAME_HEIGHT = 300;
    private static final int FRAME_X_ORIGIN = 150;
    private static final int FRAME_Y_ORIGIN = 250;
    private static final int BUTTON_WIDTH = 80;
    private static final int BUTTON_HEIGHT = 30;

    private JButton okButton;
    private JButton cancelButton;
    private JTextField namaField;
    private JRadioButton rbLaki;
    private JRadioButton rbPerempuan;
    private JCheckBox cbOlahraga, cbShopping, cbGames, cbBioskop;

    public static void main(String[] args) {
        InputDataAbsolute frame = new InputDataAbsolute();
        frame.setVisible(true);
    }

    public InputDataAbsolute() {
        Container contentPane = getContentPane();

        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setTitle("Input Data");
        setLocation(FRAME_X_ORIGIN, FRAME_Y_ORIGIN);

        contentPane.setLayout(null);
        contentPane.setBackground(Color.white);

        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(20, 20, 100, 25);
        contentPane.add(lblNama);

        namaField = new JTextField();
        namaField.setBounds(130, 20, 200, 25);
        contentPane.add(namaField);

        JLabel lblGender = new JLabel("Jenis kelamin:");
        lblGender.setBounds(20, 60, 100, 25);
        contentPane.add(lblGender);

        rbLaki = new JRadioButton("Laki - Laki");
        rbPerempuan = new JRadioButton("Perempuan");
        rbLaki.setBounds(130, 60, 100, 25);
        rbPerempuan.setBounds(240, 60, 100, 25);
        contentPane.add(rbLaki);
        contentPane.add(rbPerempuan);

        ButtonGroup group = new ButtonGroup();
        group.add(rbLaki);
        group.add(rbPerempuan);

        JLabel lblHobi = new JLabel("Hobi:");
        lblHobi.setBounds(20, 100, 100, 25);
        contentPane.add(lblHobi);

        cbOlahraga = new JCheckBox("Olahraga");
        cbShopping = new JCheckBox("Shopping");
        cbGames = new JCheckBox("Computer Games");
        cbBioskop = new JCheckBox("Nonton Bioskop");

        cbOlahraga.setBounds(130, 100, 200, 25);
        cbShopping.setBounds(130, 125, 200, 25);
        cbGames.setBounds(130, 150, 200, 25);
        cbBioskop.setBounds(130, 175, 200, 25);

        contentPane.add(cbOlahraga);
        contentPane.add(cbShopping);
        contentPane.add(cbGames);
        contentPane.add(cbBioskop);

        okButton = new JButton("OK");
        okButton.setBounds(130, 220, BUTTON_WIDTH, BUTTON_HEIGHT);
        contentPane.add(okButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(220, 220, BUTTON_WIDTH, BUTTON_HEIGHT);
        contentPane.add(cancelButton);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
