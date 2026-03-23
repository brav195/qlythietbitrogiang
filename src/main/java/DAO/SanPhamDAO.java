/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package DAO;

import Database.Connect;
import Model.SanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Trinh
 */
public class SanPhamDAO {
    
    public Connect cn = new Connect();
    
    public List<SanPham> getSanPham() throws SQLException {
        List<SanPham> list = new ArrayList<>();
        
        try (Connection conn = cn.connectSQL()) {
            String sql = "SELECT * FROM SanPham";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(new SanPham ( 
                    rs.getInt("MaSP"),
                    rs.getString("TenSP"),
                    rs.getDouble("DonGia"),
                    rs.getInt("SoLuong")
                ));
            }
        }
        return list;
    }
    
    public boolean InsertData(SanPham obj) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "INSERT INTO SanPham (TenSP, DonGia, SoLuong) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getTen());
            ps.setDouble(2, obj.getDonGia());
            ps.setInt(3, obj.getSoLuong());
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean EditData(SanPham obj) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "UPDATE SanPham SET TenSP = ?, DonGia = ?, SoLuong = ? WHERE MaSP = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getTen());
            ps.setDouble(2, obj.getDonGia());
            ps.setInt(3, obj.getSoLuong());
            ps.setInt(4, obj.getMa());
            
            int rowsAffected = ps.executeUpdate();

        if (rowsAffected == 0) {
            // In thông tin để debug khi không có dòng nào được cập nhật
            System.err.println("--- LỖI UPDATE SẢN PHẨM ---");
            System.err.println("Không có dòng nào bị ảnh hưởng. Kiểm tra MaSP!");
            System.err.println("MaSP đang tìm kiếm: " + obj.getMa());
            return false;
        }

        return rowsAffected > 0;
    
        }
    }
    
    public boolean DeletetData(int ma) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "DELETE SanPham WHERE MaSP = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ma);
            
            return ps.executeUpdate() > 0;
            
        }
    }
    
    public double getDonGia(int ma) throws SQLException { 
        try (Connection conn = cn.connectSQL()) {
            String sql = "SELECT DonGia FROM SANPHAM WHERE MaSP = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ma);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("DonGia"); 
            }
        }
        return 0;
    }   
    
    public int getSoLuong(int maSP) throws SQLException {
        String sql = "SELECT SoLuong FROM SANPHAM WHERE MaSP = ?";
        try (Connection conn = cn.connectSQL();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maSP);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("SoLuong");
            }
        }
        return 0;
    }
    
    public List<SanPham> getSPByTen(String tenLoai) throws SQLException {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE TenSP = ?";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenLoai);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SanPham(
                        rs.getInt("MaSP"),
                        rs.getString("TenSP"),
                        rs.getInt("DonGia"),
                        rs.getInt("SoLuong")
                    ));
                }
            }
        }
        return list;
    }
    
    public List<SanPham> getSPByGia(double giaTu, double giaDen) throws SQLException {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE Dongia BETWEEN ? AND ?";
        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, giaTu);
            ps.setDouble(2, giaDen);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SanPham(
                        rs.getInt("MaSP"),
                        rs.getString("TenSP"),
                        rs.getInt("DonGia"),
                        rs.getInt("SoLuong")
                    ));
                }
            }
        }
        return list;
    }
}