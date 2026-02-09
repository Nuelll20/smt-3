package app.dao;

import app.config.DB;

import java.sql.*;

public class OrderDao {
    public int createOrder(int buyerId, int total) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO orders(buyer_id, status, total) VALUES(?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, buyerId);
            ps.setString(2, "PENDING");
            ps.setInt(3, total);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return k.getInt(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addItem(int orderId, int productId, int qty, int price) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO order_items(order_id, product_id, qty, price) VALUES(?,?,?,?)")) {
            ps.setInt(1, orderId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.setInt(4, price);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void setStatus(int orderId, String status) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "UPDATE orders SET status=? WHERE id=?")) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}