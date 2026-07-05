import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DatabaseHelper {
    
    // Cấu hình kết nối SQL Server dựa trên thông tin người dùng cung cấp
    private static final String DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=QuanLySachDB;encrypt=false;trustServerCertificate=true;";
    private static final String USER = "phtphp";
    private static final String PASS = "090107";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    public static ArrayList<quanlisach> getAllBooks() {
        ArrayList<quanlisach> danhSach = new ArrayList<>();
        String sql = "SELECT idSach, tenSach, soLuong, donGia, tenTacGia, theLoai, soLanMuon FROM Sach";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Tái sử dụng class QuanLiKhoSach để chứa dữ liệu vì quanlisach là abstract
                QuanLiKhoSach sach = new QuanLiKhoSach(
                        rs.getString("idSach"),
                        rs.getString("tenSach"),
                        rs.getInt("soLuong"),
                        rs.getDouble("donGia"),
                        rs.getString("tenTacGia"),
                        rs.getString("theLoai"),
                        rs.getInt("soLanMuon")
                );
                danhSach.add(sach);
            }

        } catch (SQLException e) {
            System.err.println("Lỗi kết nối cơ sở dữ liệu: " + e.getMessage());
        }

        return danhSach;
    }
}
