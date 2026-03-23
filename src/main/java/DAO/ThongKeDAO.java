package DAO;

import Database.Connect;
import java.sql.*;

public class ThongKeDAO {

    // ==== 1. TỔNG QUAN (Doanh thu – Chi phí – Lợi nhuận) ====
    public static ResultSet getTongQuan(java.sql.Date from, java.sql.Date to) throws Exception {
        Connection conn = new Connect().connectSQL();

        String sql =
            "SELECT " +
            "    SUM(CT.SoLuong * CT.DonGia) AS TongDT, " +
            "    0 AS TongCP, " +   // Database KHÔNG có giá nhập → CP = 0
            "    SUM(CT.SoLuong * CT.DonGia) AS LoiNhuan " +
            "FROM HOADON HD " +
            "JOIN CHITIETHOADON CT ON HD.MaHD = CT.MaHD " +
            "WHERE HD.NgayLap BETWEEN ? AND ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDate(1, from);
        ps.setDate(2, to);

        return ps.executeQuery();
    }

    // ==== 2. THỐNG KÊ THEO NGÀY ====
    public static ResultSet getThongKe(java.sql.Date from, java.sql.Date to) throws Exception {
        Connection conn = new Connect().connectSQL();

        String sql =
            "SELECT " +
            "    HD.NgayLap AS Ngay, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS DoanhThu, " +
            "    0 AS ChiPhi, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS LoiNhuan " +
            "FROM HOADON HD " +
            "JOIN CHITIETHOADON CT ON HD.MaHD = CT.MaHD " +
            "WHERE HD.NgayLap BETWEEN ? AND ? " +
            "GROUP BY HD.NgayLap " +
            "ORDER BY HD.NgayLap";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDate(1, from);
        ps.setDate(2, to);

        return ps.executeQuery();
    }

    // ==== 3. THỐNG KÊ THEO NHÂN VIÊN ====
    public static ResultSet getThongKeTheoNhanVien(java.sql.Date from, java.sql.Date to, int maNV) throws Exception {
        Connection conn = new Connect().connectSQL();

        String sql =
            "SELECT " +
            "    HD.NgayLap AS Ngay, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS DoanhThu, " +
            "    0 AS ChiPhi, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS LoiNhuan " +
            "FROM HOADON HD " +
            "JOIN CHITIETHOADON CT ON HD.MaHD = CT.MaHD " +
            "WHERE HD.NgayLap BETWEEN ? AND ? AND HD.MaNV = ? " +
            "GROUP BY HD.NgayLap " +
            "ORDER BY HD.NgayLap";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDate(1, from);
        ps.setDate(2, to);
        ps.setInt(3, maNV);

        return ps.executeQuery();
    }

    // ==== 4. THỐNG KÊ THEO SẢN PHẨM ====
    public static ResultSet getThongKeTheoSanPham(java.sql.Date from, java.sql.Date to, int maSP) throws Exception {
        Connection conn = new Connect().connectSQL();

        String sql =
            "SELECT " +
            "    HD.NgayLap AS Ngay, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS DoanhThu, " +
            "    0 AS ChiPhi, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS LoiNhuan " +
            "FROM HOADON HD " +
            "JOIN CHITIETHOADON CT ON HD.MaHD = CT.MaHD " +
            "WHERE HD.NgayLap BETWEEN ? AND ? AND CT.MaSP = ? " +
            "GROUP BY HD.NgayLap " +
            "ORDER BY HD.NgayLap";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDate(1, from);
        ps.setDate(2, to);
        ps.setInt(3, maSP);

        return ps.executeQuery();
    }

    // ==== 5. THỐNG KÊ THEO KHÁCH HÀNG ====
    public static ResultSet getThongKeTheoKhachHang(java.sql.Date from, java.sql.Date to, int maKH) throws Exception {
        Connection conn = new Connect().connectSQL();

        String sql =
            "SELECT " +
            "    HD.NgayLap AS Ngay, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS DoanhThu, " +
            "    0 AS ChiPhi, " +
            "    SUM(CT.SoLuong * CT.DonGia) AS LoiNhuan " +
            "FROM HOADON HD " +
            "JOIN CHITIETHOADON CT ON HD.MaHD = CT.MaHD " +
            "WHERE HD.NgayLap BETWEEN ? AND ? AND HD.MaKH = ? " +
            "GROUP BY HD.NgayLap " +
            "ORDER BY HD.NgayLap";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDate(1, from);
        ps.setDate(2, to);
        ps.setInt(3, maKH);

        return ps.executeQuery();
    }
}
