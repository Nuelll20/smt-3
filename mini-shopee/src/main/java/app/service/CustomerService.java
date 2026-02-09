package app.service;

/**
 * CustomerService — fitur untuk CUSTOMER (lihat produk, keranjang, checkout).
 */
import app.config.DB;
import app.dao.OrderDao;
import app.dao.ProductDao;
import app.model.Product;

import java.sql.*;
import java.util.*;
public class CustomerService {
    private final ProductDao productDao = new ProductDao();
    private final OrderDao orderDao = new OrderDao();

    public List<Product> browse() {
        return productDao.all();
    }

    public void addToCart(int buyerId, int productId, int qty) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO carts(buyer_id, product_id, qty) VALUES(?,?,?) " +
                                "ON CONFLICT(buyer_id, product_id) DO UPDATE SET qty=qty+excluded.qty")) {
            ps.setInt(1, buyerId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> viewCart(int buyerId) {
        List<String> lines = new ArrayList<>();
        String sql = "SELECT c.product_id,p.name,p.price,c.qty,(p.price*c.qty) AS subtotal " +
                "FROM carts c JOIN products p ON p.id=c.product_id WHERE c.buyer_id=?";
        try (Connection c = DB.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, buyerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lines.add(String.format("#%d %s x%d @%d = %d",
                            rs.getInt(1), rs.getString(2), rs.getInt(4), rs.getInt(3), rs.getInt(5)));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lines;
    }

    public int checkout(int buyerId) {
        try (Connection c = DB.get()) {
            c.setAutoCommit(false);
            int total = 0;
            List<int[]> items = new ArrayList<>(); // productId, qty, price

            // Ambil isi keranjang
            String q = "SELECT c.product_id, c.qty, p.price, p.stock FROM carts c JOIN products p ON p.id=c.product_id WHERE c.buyer_id=?";
            try (PreparedStatement ps = c.prepareStatement(q)) {
                ps.setInt(1, buyerId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int pid = rs.getInt(1), qty = rs.getInt(2), price = rs.getInt(3), stock = rs.getInt(4);
                        if (qty > stock)
                            throw new RuntimeException("Stok kurang untuk produk id=" + pid);
                        total += qty * price;
                        items.add(new int[] { pid, qty, price });
                    }
                }
            }

            if (items.isEmpty())
                throw new RuntimeException("Keranjang kosong");

            // Buat order
            int orderId = orderDao.createOrder(buyerId, total);
            for (int[] it : items) {
                orderDao.addItem(orderId, it[0], it[1], it[2]);
                int newStock = productDao.find(it[0]).stock - it[1];
                productDao.updateStock(it[0], newStock);
            }

            try (PreparedStatement clr = c.prepareStatement("DELETE FROM carts WHERE buyer_id=?")) {
                clr.setInt(1, buyerId);
                clr.executeUpdate();
            }

            c.commit();
            return orderId;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}