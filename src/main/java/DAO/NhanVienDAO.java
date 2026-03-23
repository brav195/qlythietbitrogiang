/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.*;
import Database.Connect;
import Model.NhanVien;
import java.util.*;

/**
 *
 * @author Trinh
 */
public class NhanVienDAO {
    
    Connect cn = new Connect();
    
    public List<NhanVien> getNhanVien() throws SQLException {
        List<NhanVien> list = new ArrayList<>();
        
        try (Connection conn = cn.connectSQL()) {
            String sql = "SELECT * FROM NHANVIEN";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(new NhanVien ( 
                    rs.getInt("MaNV"),
                    rs.getString("TenNV"),
                    rs.getString("SDT"),
                    rs.getString("ChucVu")
                ));
            }
        } 
        return list;
    }
    
    public String getTenNVById(int id) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String tennv = "";
            String sql = "SELECT TenNV FROM NHANVIEN WHERE MaNV = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                 tennv = rs.getString("TenNV");
            }
            return tennv;
        }
    }
    
    public boolean InsertData(NhanVien obj) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "INSERT INTO NHANVIEN (TenNV, SDT, ChucVu) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getTen());
            ps.setString(2, obj.getSdt());
            ps.setString(3, obj.getChucvu());
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean EditData(NhanVien obj) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "UPDATE NHANVIEN SET TenNV = ?, SDT = ?, ChucVu = ? WHERE MaNV = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getTen());
            ps.setString(2, obj.getSdt());
            ps.setString(3, obj.getChucvu());
            ps.setInt(4, obj.getMa());
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean DeletetData(int ma) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "DELETE NHANVIEN WHERE MaNV = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ma);
            
            return ps.executeUpdate() > 0; 
        }
    }
}