package DAO;

import Database.Connect;
import Model.CTHoaDon;
import java.sql.*;
import java.util.*;

public class CTHoaDonDAO {
    
    final Connect cn = new Connect();
    
    public List<CTHoaDon> getCTHoaDonByMaHD(int id) throws SQLException {
        List<CTHoaDon> list = new ArrayList<>();
        try (Connection conn = cn.connectSQL()) {
            String sql = "SELECT * FROM cthoadon WHERE maHD = ?"; // ✅ sửa tên bảng + cột
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CTHoaDon(
                    rs.getInt("maHD"), rs.getInt("maSP"),
                    rs.getInt("soLuong"), rs.getDouble("donGia")
                ));
            }
        }
        return list;
    }

    public boolean InsertData(CTHoaDon ct) throws SQLException {
        // ✅ DB có trigger tự trừ kho + tính thanhTien nên KHÔNG cần update sanpham ở đây
        String insert = "INSERT INTO cthoadon (maHD, maSP, soLuong, donGia, thanhTien) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = cn.connectSQL();
             PreparedStatement ps = conn.prepareStatement(insert)) {
            ps.setInt(1, ct.getMaHD());
            ps.setInt(2, ct.getMaSP());
            ps.setInt(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia());
            ps.setDouble(5, ct.getThanhTien());
            ps.executeUpdate();
            return true;
        }
    }

    public boolean UpdateData(CTHoaDon ct, int oldSoLuong) throws SQLException {
        int soLuongLech = oldSoLuong - ct.getSoLuong();
        
        String update = "UPDATE cthoadon SET soLuong = ?, donGia = ?, thanhTien = ? WHERE maHD = ? AND maSP = ?";
        String updateSP = "UPDATE sanpham SET soLuong = soLuong + ? WHERE maSP = ?";
        
        try (Connection conn = cn.connectSQL()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(update);
                 PreparedStatement psRevert = conn.prepareStatement(updateSP)) {
                ps.setInt(1, ct.getSoLuong());
                ps.setDouble(2, ct.getDonGia());
                ps.setDouble(3, ct.getThanhTien());
                ps.setInt(4, ct.getMaHD());
                ps.setInt(5, ct.getMaSP());
                ps.executeUpdate();

                psRevert.setInt(1, soLuongLech);
                psRevert.setInt(2, ct.getMaSP());
                psRevert.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
    
    public boolean DeleteData(int maHD, int maSP) throws SQLException {
        String getQty = "SELECT soLuong FROM cthoadon WHERE maHD = ? AND maSP = ?";
        String delete = "DELETE FROM cthoadon WHERE maHD = ? AND maSP = ?";
        String restore = "UPDATE sanpham SET soLuong = soLuong + ? WHERE maSP = ?";
        
        try (Connection conn = cn.connectSQL()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psGet = conn.prepareStatement(getQty);
                 PreparedStatement psDel = conn.prepareStatement(delete);
                 PreparedStatement psRestore = conn.prepareStatement(restore)) {

                psGet.setInt(1, maHD);
                psGet.setInt(2, maSP);
                int qty = 0;
                try (ResultSet rs = psGet.executeQuery()) {
                    if (rs.next()) qty = rs.getInt("soLuong");
                }

                psDel.setInt(1, maHD);
                psDel.setInt(2, maSP);
                psDel.executeUpdate();

                if (qty > 0) {
                    psRestore.setInt(1, qty);
                    psRestore.setInt(2, maSP);
                    psRestore.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}