import java.sql.*;

public class ProgramJDBC {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db_mahasiswa?useSSL=false&serverTimezone=UTC",
                "root", ""
            );
            System.out.println("Koneksi ke MySQL berhasil!");
            conn.close();
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}
