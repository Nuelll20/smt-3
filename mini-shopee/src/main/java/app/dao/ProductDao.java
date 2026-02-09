package app.dao;
import app.config.DB;
import app.model.Product;
import java.sql.*;
import java.util.*;

public class ProductDao {
    private Product map(ResultSet rs) throws Exception {
        Product p = new Product();
        p.id = rs.getInt("id");
        p.shopId = rs.getInt("shop_id");
        p.name = rs.getString("name");
        p.price = rs.getInt("price");
        p.stock = rs.getInt("stock");
        return p;
    }

    public int create(int shopId, String name, int price, int stock) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO products(shop_id, name, price, stock) VALUES(?,?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, shopId);
            ps.setString(2, name);
            ps.setInt(3, price);
            ps.setInt(4, stock);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return k.getInt(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Product find(int id) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT id, shop_id, name, price, stock FROM products WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Product> byShop(int shopId) {
        List<Product> list = new ArrayList<>();
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT id, shop_id, name, price, stock FROM products WHERE shop_id=? ORDER BY id")) {
            ps.setInt(1, shopId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    list.add(map(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<Product> all() {
        List<Product> list = new ArrayList<>();
        try (Connection c = DB.get(); Statement st = c.createStatement()) {
            try (ResultSet rs = st.executeQuery("SELECT id, shop_id, name, price, stock FROM products ORDER BY id")) {
                while (rs.next())
                    list.add(map(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public void updateStock(int id, int newStock) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "UPDATE products SET stock=? WHERE id=?")) {
            ps.setInt(1, newStock);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}