package app.dao;

import app.config.DB;
import app.model.Shop;

import java.sql.*;
import java.util.*;

public class ShopDao {
    private Shop map(ResultSet rs) throws Exception {
        Shop s = new Shop();
        s.id = rs.getInt("id");
        s.name = rs.getString("name");
        s.ownerId = rs.getInt("owner_id");
        return s;
    }

    public int create(String name, int ownerId) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO shops(name, owner_id) VALUES(?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setInt(2, ownerId);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return k.getInt(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Shop findByOwner(int ownerId) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT id, name, owner_id FROM shops WHERE owner_id=?")) {
            ps.setInt(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Shop> findAll() {
        List<Shop> list = new ArrayList<>();
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT id, name, owner_id FROM shops ORDER BY id")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    list.add(map(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}