package app.gui;

import app.model.Product;
import app.model.User;
import app.service.CustomerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CustomerFrame extends JFrame {
    private final User user;
    private final CustomerService svc = new CustomerService();

    private final DefaultTableModel model = new DefaultTableModel(new Object[] { "ID", "Produk", "Harga", "Stok" }, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    private final JButton btnRefresh  = new JButton("Muat Ulang");
    private final JButton btnAdd      = new JButton("Tambah ke Keranjang");
    private final JButton btnCart     = new JButton("Lihat Keranjang");
    private final JButton btnCheckout = new JButton("Checkout");
    private final JButton btnLogout   = new JButton("Logout");

    public CustomerFrame(User user) {
        super("Mini-Shopee — Customer");
        this.user = user;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);

        // Header
        JLabel hdr = new JLabel("Halo, " + user.username + " — Selamat berbelanja!");
        hdr.setFont(hdr.getFont().deriveFont(Font.BOLD, 16f));
        hdr.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        table.setRowHeight(24);
        JScrollPane sp = new JScrollPane(table);

        // Toolbar
        JToolBar tb = new JToolBar(); 
        tb.setFloatable(false);
        tb.add(btnRefresh); tb.addSeparator();
        tb.add(btnAdd); tb.add(btnCart); tb.add(btnCheckout);
        tb.add(Box.createHorizontalGlue());
        tb.add(btnLogout);

        // Layout
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        root.add(hdr, BorderLayout.NORTH);
        root.add(sp,  BorderLayout.CENTER);
        root.add(tb,  BorderLayout.SOUTH);
        setContentPane(root);

        // Actions
        btnRefresh.addActionListener(e -> loadProducts());
        btnAdd.addActionListener(e -> addToCart());
        btnCart.addActionListener(e -> showCart());
        btnCheckout.addActionListener(e -> checkout());
        btnLogout.addActionListener(e -> logout());

        // initial load
        loadProducts();
    }

    // ================== METHODS (diluar constructor) ==================

    // muat ulang tabel produk
    private void loadProducts() {
        model.setRowCount(0);
        List<Product> all = svc.browse();
        for (Product p : all) {
            model.addRow(new Object[]{ p.id, p.name, Ui.rp(p.price), p.stock });
        }
    }

    // ambil productId dari baris yang dipilih
    private Integer selectedProductId() {
        int row = table.getSelectedRow();
        if (row < 0) return null;
        Object val = model.getValueAt(row, 0);
        return (val instanceof Integer) ? (Integer) val : Integer.parseInt(val.toString());
    }

    // tambah item ke keranjang
    private void addToCart() {
        Integer pid = selectedProductId();
        if (pid == null) {
            JOptionPane.showMessageDialog(this, "Pilih produk dulu.");
            return;
        }
        String sQty = JOptionPane.showInputDialog(this, "Jumlah?", "1");
        if (sQty == null) return;
        try {
            int qty = Integer.parseInt(sQty.trim());
            if (qty <= 0) throw new NumberFormatException();
            svc.addToCart(user.id, pid, qty);
            JOptionPane.showMessageDialog(this, "Ditambahkan ke keranjang.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Jumlah tidak valid.");
        }
    }

    // tampilkan isi keranjang
    private void showCart() {
        List<String> lines = svc.viewCart(user.id);
        if (lines.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang kosong");
            return;
        }
        JTextArea ta = new JTextArea(String.join("\n", lines));
        ta.setEditable(false); 
        ta.setRows(10); 
        ta.setColumns(36);
        JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Keranjang",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // checkout
    private void checkout() {
        try {
            int orderId = svc.checkout(user.id);
            JOptionPane.showMessageDialog(this, "Order dibuat: #" + orderId + " (PENDING)");
            loadProducts();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // logout
    private void logout() {
        dispose();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
