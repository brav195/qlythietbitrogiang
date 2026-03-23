/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Database.Connect;
import Model.KhachHang;
import java.sql.*;
import java.util.*;

/**
 *
 * @author Trinh
 */
public class KhachHangDAO {
       
    public Connect cn = new Connect();
    
    public List<KhachHang> getKhachHang() throws SQLException {
        List<KhachHang> list = new ArrayList<>();
        
        try (Connection conn = cn.connectSQL()) {
            String sql = "SELECT * FROM KhachHang";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(new KhachHang ( 
                    rs.getInt("MaKH"),
                    rs.getString("TenKH"),
                    rs.getString("SDT"),
                    rs.getString("DiaChi")
                ));
            }
        }
        return list;
    }
    
    public boolean InsertData(KhachHang obj) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "INSERT INTO KhachHang (TenKH, SDT, DiaChi) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getTen());
            ps.setString(2, obj.getSdt());
            ps.setString(3, obj.getDiachi());
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean EditData(KhachHang obj) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "UPDATE KhachHang SET TenKH = ?, SDT = ?, DiaChi = ? WHERE MaKH = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, obj.getTen());
            ps.setString(2, obj.getSdt());
            ps.setString(3, obj.getDiachi());
            ps.setInt(4, obj.getMa());
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean DeletetData(int ma) throws SQLException {
        try (Connection conn = cn.connectSQL()) {
            String sql = "DELETE KhachHang WHERE MaKH = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ma);
            
            return ps.executeUpdate() > 0;
        }
    }
}
