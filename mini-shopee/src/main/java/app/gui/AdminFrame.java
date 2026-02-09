package app.gui;

import app.model.User;
import javax.swing.*;

public class AdminFrame extends JFrame {
    public AdminFrame(User user) {
        super("Mini‑Shopee — Admin");
        setSize(720, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JLabel("Dashboard Admin (akan kita isi di langkah berikutnya)"));
    }
}