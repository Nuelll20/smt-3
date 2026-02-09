package app.gui;

import app.model.Role;
import app.model.User;
import app.service.AuthService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField tfUser = new JTextField(18);
    private final JPasswordField pfPass = new JPasswordField(18);
    private final JButton btnLogin = new JButton("Login");
    private final JLabel lblStatus = new JLabel(" ");

    private final AuthService auth = new AuthService();

    public LoginFrame() {
        super("Mini‑Shopee — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 280);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.WEST;
        JLabel title = new JLabel("Selamat datang di Mini‑Shopee");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        root.add(title, c);

        c.gridy++;
        root.add(new JLabel("Username"), c);
        c.gridy++;
        root.add(tfUser, c);
        c.gridy++;
        root.add(new JLabel("Password"), c);
        c.gridy++;
        root.add(pfPass, c);
        c.gridy++;
        btnLogin.addActionListener(e -> doLogin());
        root.add(btnLogin, c);

        c.gridy++;
        lblStatus.setForeground(new Color(180, 0, 0));
        root.add(lblStatus, c);

        setContentPane(root);
        getRootPane().setDefaultButton(btnLogin);
    }

    private void doLogin() {
        String u = tfUser.getText().trim();
        String p = new String(pfPass.getPassword());
        if (u.isEmpty() || p.isEmpty()) {
            lblStatus.setText("Isi username & password.");
            return;
        }
        User user = auth.login(u, p);
        if (user == null) {
            lblStatus.setText("Login gagal.");
            return;
        }
        // Route ke dashboard sesuai role
        SwingUtilities.invokeLater(() -> {
            switch (user.role) {
                case ADMIN -> new AdminFrame(user).setVisible(true);
                case SELLER -> new SellerFrame(user).setVisible(true);
                case CUSTOMER -> new CustomerFrame(user).setVisible(true);
            }
        });
        dispose();
    }
}