package app.dao;

import app.config.DB;
import app.model.Role;
import app.model.User;

import java.sql.*;

public class UserDao {
    private User map(ResultSet rs) throws Exception {
        User u = new User();
        u.id = rs.getInt("id");
        u.username = rs.getString("username");
        u.passwordHash = rs.getString("password_hash");
        u.role = Role.valueOf(rs.getString("role"));
        return u;
    }

    public User findById(int id) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT id, username, password_hash, role FROM users WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public User findByUsername(String username) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "SELECT id, username, password_hash, role FROM users WHERE username=?")) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public int create(String username, String passwordHash, Role role) {
        try (Connection c = DB.get();
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO users(username, password_hash, role) VALUES(?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, role.name());
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return k.getInt(1);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}