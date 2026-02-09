package app.config;

import java.sql.*;

/**
 * DB.java — Mengelola koneksi SQLite + bootstrap schema + seeding data awal.
 *
 * Catatan:
 * - File database: mini_shopee.db (dibuat otomatis di root project saat runtime).
 * - PRAGMA foreign_keys = ON untuk menjaga relasi.
 * - Memanggil seed() hanya saat tabel users masih kosong (first run).
 */
public class DB {
    private static final String URL = "jdbc:sqlite:mini_shopee.db";

    /**
     * Static initializer akan dieksekusi saat kelas ini pertama kali di-load.
     * Di sini kita buat tabel-tabel yang dibutuhkan, lalu seeding data contoh.
     */
    static {
        try (Connection c = get(); Statement st = c.createStatement()) {
            c.setAutoCommit(false);

            // Jaga integritas relasi
            st.executeUpdate("PRAGMA foreign_keys = ON");

            // ==== TABEL USERS ====
            st.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "username TEXT UNIQUE NOT NULL,\n" +
                    "password_hash TEXT NOT NULL,\n" +
                    "role TEXT NOT NULL CHECK (role IN ('ADMIN','SELLER','CUSTOMER')),\n" +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP\n" +
                    ")");

            // ==== TABEL SHOPS ====
            st.executeUpdate("CREATE TABLE IF NOT EXISTS shops (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "name TEXT NOT NULL,\n" +
                    "owner_id INTEGER NOT NULL,\n" +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP,\n" +
                    "FOREIGN KEY(owner_id) REFERENCES users(id) ON DELETE CASCADE\n" +
                    ")");

            // ==== TABEL PRODUCTS ====
            st.executeUpdate("CREATE TABLE IF NOT EXISTS products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "shop_id INTEGER NOT NULL,\n" +
                    "name TEXT NOT NULL,\n" +
                    "price INTEGER NOT NULL,\n" +
                    "stock INTEGER NOT NULL,\n" +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP,\n" +
                    "FOREIGN KEY(shop_id) REFERENCES shops(id) ON DELETE CASCADE\n" +
                    ")");

            // ==== TABEL ORDERS ====
            st.executeUpdate("CREATE TABLE IF NOT EXISTS orders (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "buyer_id INTEGER NOT NULL,\n" +
                    "status TEXT NOT NULL CHECK (status IN ('PENDING','PAID','CANCELLED','SHIPPED','COMPLETED')),\n" +
                    "total INTEGER NOT NULL,\n" +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP,\n" +
                    "FOREIGN KEY(buyer_id) REFERENCES users(id)\n" +
                    ")");

            // ==== TABEL ORDER_ITEMS ====
            st.executeUpdate("CREATE TABLE IF NOT EXISTS order_items (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "order_id INTEGER NOT NULL,\n" +
                    "product_id INTEGER NOT NULL,\n" +
                    "qty INTEGER NOT NULL,\n" +
                    "price INTEGER NOT NULL,\n" +
                    "FOREIGN KEY(order_id) REFERENCES orders(id) ON DELETE CASCADE,\n" +
                    "FOREIGN KEY(product_id) REFERENCES products(id)\n" +
                    ")");

            // ==== TABEL CARTS (keranjang) ====
            st.executeUpdate("CREATE TABLE IF NOT EXISTS carts (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                    "buyer_id INTEGER NOT NULL,\n" +
                    "product_id INTEGER NOT NULL,\n" +
                    "qty INTEGER NOT NULL,\n" +
                    "UNIQUE(buyer_id, product_id),\n" +
                    "FOREIGN KEY(buyer_id) REFERENCES users(id),\n" +
                    "FOREIGN KEY(product_id) REFERENCES products(id)\n" +
                    ")");

            c.commit();
            seed();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Mendapatkan koneksi ke SQLite DB */
    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Seeding data awal agar bisa langsung diuji: 1 admin, 1 seller + 1 toko, 1 customer, dan beberapa produk.
     * Hanya dijalankan saat users masih kosong.
     */
    private static void seed() throws Exception {
        try (Connection c = get()) {
            c.setAutoCommit(false);

            // Jika sudah ada user, anggap sudah pernah di-seed
            try (PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM users"); ResultSet rs = ps.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    c.rollback();
                    return;
                }
            }

            // Hash password (menggunakan PasswordUtil di langkah utils)
            String adminPass = app.utils.PasswordUtil.hash("admin123");
            String sellerPass = app.utils.PasswordUtil.hash("seller123");
            String custPass = app.utils.PasswordUtil.hash("user123");

            // Insert admin & seller
            try (PreparedStatement ins = c.prepareStatement(
                    "INSERT INTO users(username,password_hash,role) VALUES(?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                // Admin
                ins.setString(1, "admin");
                ins.setString(2, adminPass);
                ins.setString(3, "ADMIN");
                ins.executeUpdate();

                // Seller
                ins.setString(1, "seller1");
                ins.setString(2, sellerPass);
                ins.setString(3, "SELLER");
                ins.executeUpdate();
            }

            // Ambil id seller1
            int sellerId;
            try (PreparedStatement q = c.prepareStatement("SELECT id FROM users WHERE username='seller1'")) {
                try (ResultSet rs = q.executeQuery()) { rs.next(); sellerId = rs.getInt(1); }
            }

            // Insert customer
            try (PreparedStatement ins = c.prepareStatement(
                    "INSERT INTO users(username,password_hash,role) VALUES(?,?,?)")) {
                ins.setString(1, "budi");
                ins.setString(2, custPass);
                ins.setString(3, "CUSTOMER");
                ins.executeUpdate();
            }

            // Buat 1 toko milik seller1
            int shopId;
            try (PreparedStatement s = c.prepareStatement(
                    "INSERT INTO shops(name,owner_id) VALUES(?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                s.setString(1, "Toko Seller Satu");
                s.setInt(2, sellerId);
                s.executeUpdate();
                try (ResultSet k = s.getGeneratedKeys()) { k.next(); shopId = k.getInt(1); }
            }

            // Tambah beberapa produk contoh
            try (PreparedStatement p = c.prepareStatement(
                    "INSERT INTO products(shop_id,name,price,stock) VALUES(?,?,?,?)")) {
                p.setInt(1, shopId); p.setString(2, "Kaos Polos");       p.setInt(3,  75000); p.setInt(4, 20); p.executeUpdate();
                p.setInt(1, shopId); p.setString(2, "Celana Jeans");      p.setInt(3, 180000); p.setInt(4, 10); p.executeUpdate();
                p.setInt(1, shopId); p.setString(2, "Sepatu Sneakers");   p.setInt(3, 350000); p.setInt(4,  5); p.executeUpdate();
            }

            c.commit();
            System.out.println("Seed data created. Admin: admin/admin123, Seller: seller1/seller123, Customer: budi/user123");
        }
    }
}
