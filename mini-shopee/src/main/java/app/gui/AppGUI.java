package app.gui;

import javax.swing.*;

public class AppGUI {
    public static void main(String[] args) {
        // Paksa inisialisasi DB (membuat schema + seed jika kosong)
        try {
            Class.forName("app.config.DB");
        } catch (Exception ignored) {
        }

        // Set Look & Feel ke Nimbus (bawaan Java, tampilan modern)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            /* abaikan, fallback ke default */ }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}