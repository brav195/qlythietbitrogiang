package DAO;

import Database.Connect;
import Model.HoaDon;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {
    private final Connect cn = new Connect();

    public List<HoaDon> getHoaDon() throws SQLException {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT maHD, maNV, maKH, ngayLap, tongTien FROM hoadon ORDER BY maHD DESC";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                HoaDon hd = new HoaDon(
                        rs.getInt("maHD"),
                        rs.getInt("maNV"),
                        rs.getInt("maKH"),   // ✅ thêm
                        rs.getDate("ngayLap"),
                        rs.getDouble("tongTien")
                );
                list.add(hd);
            }
        }
        return list;
    }

    public int InsertData(HoaDon hd) throws SQLException {
        // ✅ thêm maKH vào SQL
        String sql = "INSERT INTO hoadon (maNV, maKH, ngayLap, tongTien) VALUES (?, ?, CURDATE(), ?)";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, hd.getMaNV());
            ps.setInt(2, hd.getMaKH()); // ✅ thêm
            ps.setDouble(3, hd.getTongTien());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public boolean DeleteData(int maHD) throws SQLException {
        String sql = "DELETE FROM hoadon WHERE maHD=?";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHD);
            return ps.executeUpdate() > 0;
        }
    }

    public void updateTongTien(int maHD) throws SQLException {
        String sql = "UPDATE hoadon " +
                "SET tongTien = (SELECT COALESCE(SUM(thanhTien),0) FROM cthoadon WHERE maHD = ?) " +
                "WHERE maHD = ?";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHD);
            ps.setInt(2, maHD);
            ps.executeUpdate();
        }
    }

    public double getTongTien(int maHD) throws SQLException {
        String sql = "SELECT COALESCE(SUM(thanhTien),0) FROM cthoadon WHERE maHD = ?";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHD);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0;
    }
}