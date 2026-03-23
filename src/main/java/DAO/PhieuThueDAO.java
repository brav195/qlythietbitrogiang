package DAO;

import Database.Connect;
import Model.PhieuThue;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PhieuThueDAO {

    // LOAD ALL
    public List<PhieuThue> findAll() throws Exception {
        List<PhieuThue> list = new ArrayList<>();

        String sql = "SELECT maPhieu, thietBi, soLuong, nguoiThue, ngayThue, ngayTraDuKien, ngayTraThucTe, trangThai " +
                "FROM phieuthue ORDER BY maPhieu DESC";

        Connection conn = new Connect().connectSQL();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            PhieuThue p = new PhieuThue(
                    rs.getInt("maPhieu"),
                    rs.getString("thietBi"),
                    rs.getInt("soLuong"),
                    rs.getString("nguoiThue"),
                    rs.getDate("ngayThue"),
                    rs.getDate("ngayTraDuKien"),
                    rs.getDate("ngayTraThucTe"),
                    rs.getString("trangThai")
            );
            list.add(p);
        }

        rs.close();
        ps.close();
        conn.close();

        return list;
    }

    // INSERT
    public void insert(PhieuThue p) throws Exception {
        String sql = "INSERT INTO phieuthue(thietBi, soLuong, nguoiThue, ngayThue, ngayTraDuKien, ngayTraThucTe, trangThai) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection conn = new Connect().connectSQL();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getThietBi());
        ps.setInt(2, p.getSoLuong());
        ps.setString(3, p.getNguoiThue());
        ps.setDate(4, p.getNgayThue());
        ps.setDate(5, p.getNgayTraDuKien());
        ps.setDate(6, p.getNgayTraThucTe());
        ps.setString(7, p.getTrangThai());

        ps.executeUpdate();

        ps.close();
        conn.close();
    }

    // UPDATE
    public void update(PhieuThue p) throws Exception {
        String sql = "UPDATE phieuthue SET thietBi=?, soLuong=?, nguoiThue=?, ngayThue=?, ngayTraDuKien=?, ngayTraThucTe=?, trangThai=? " +
                "WHERE maPhieu=?";

        Connection conn = new Connect().connectSQL();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getThietBi());
        ps.setInt(2, p.getSoLuong());
        ps.setString(3, p.getNguoiThue());
        ps.setDate(4, p.getNgayThue());
        ps.setDate(5, p.getNgayTraDuKien());
        ps.setDate(6, p.getNgayTraThucTe());
        ps.setString(7, p.getTrangThai());
        ps.setInt(8, p.getMaPhieu());

        ps.executeUpdate();

        ps.close();
        conn.close();
    }

    // DELETE
    public void delete(int maPhieu) throws Exception {
        String sql = "DELETE FROM phieuthue WHERE maPhieu=?";

        Connection conn = new Connect().connectSQL();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, maPhieu);
        ps.executeUpdate();

        ps.close();
        conn.close();
    }
    
}
