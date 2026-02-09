package app.gui;

import app.model.User;
import javax.swing.*;

public class SellerFrame extends JFrame {
    public SellerFrame(User user) {
        super("Mini‑Shopee — Seller");
        setSize(720, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JLabel("Dashboard Seller (akan kita isi di langkah berikutnya)"));
    }
}