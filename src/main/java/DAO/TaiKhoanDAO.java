/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Database.Connect;
import Model.TaiKhoan;
import java.sql.*;
import java.util.*;

/**
 *
 * @author Trinh
 */
public class TaiKhoanDAO {
    
    Connect cn = new Connect();
    
    // Đăng ký tài khoản
public boolean dangKy(TaiKhoan tk) throws SQLException {
    String sql = "INSERT INTO taikhoan (tenDangNhap, matKhau, quyen) VALUES (?, ?, ?)";

    try (Connection conn = cn.connectSQL();
         PreparedStatement ps = conn.prepareStatement(sql)) 
    {
        ps.setString(1, tk.getTenDangNhap());
        ps.setString(2, tk.getMatKhau());
        ps.setString(3, tk.getVaiTro()); // ✅ ĐÚNG

        return ps.executeUpdate() > 0;
    }
}

    
public TaiKhoan dangNhap(String user, String pass) throws SQLException {
    String sql = "SELECT * FROM taikhoan WHERE tenDangNhap = ? AND matKhau = ?";

    try (Connection conn = cn.connectSQL();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, user);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new TaiKhoan(
                rs.getString("tenDangNhap"),
                rs.getString("matKhau"),
                rs.getInt("maNV"),     // nếu bảng có cột này
                rs.getString("quyen")  // đúng tên cột trong DB
            );
        }
    }
    return null;
}


  
    
    // Kiểm tra username tồn tại
    public boolean checkTrungUser(String user) throws SQLException {
        String sql = "SELECT 1 FROM TaiKhoan WHERE TenDangNhap = ?";

        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }
    
    public boolean checkTrungTK(int ma) throws SQLException {
        String sql = "SELECT 1 FROM TaiKhoan WHERE MaNV = ?";

        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setInt(1, ma);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }
    
    public List<TaiKhoan> getTaiKhoan() throws SQLException {
        List<TaiKhoan> list = new ArrayList<>();
        String sql = "SELECT * FROM TAIKHOAN";
        
        try (Connection conn = cn.connectSQL();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add (new TaiKhoan (
                        rs.getString("TenDangNhap"),
                        rs.getString("MatKhau"),
                        rs.getString("VaiTro")    
                ));          
            }
        }
        return list;
    }
    
    public boolean DeleteTK(int ma) throws SQLException {
        String sql = "DELETE TAIKHOAN WHERE MaNV = ?";
        try (Connection conn = cn.connectSQL()) {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ma);
            
            return ps.executeUpdate() > 0;
        }
    }
}