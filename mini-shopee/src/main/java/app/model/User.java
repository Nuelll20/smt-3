package app.model;

/**
 * Representasi entitas pengguna sistem.
 */
public class User {
    public int id;
    public String username;
    public String passwordHash;
    public Role role;

    @Override
    public String toString() {
        return String.format("User{id=%d, username='%s', role=%s}", id, username, role);
    }
}