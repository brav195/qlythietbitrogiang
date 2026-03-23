/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import DAO.SanPhamDAO;
import Model.SanPham;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Trinh
 */
public class TimKiemBUS {
    SanPhamDAO spdao = new SanPhamDAO();
    
    public List<SanPham> getTKByTen(String ten) throws SQLException {
        return spdao.getSPByTen(ten);
    }
    
    public List<SanPham> getTKByGia(double giaTu, double giaDen) throws SQLException {
        return spdao.getSPByGia(giaTu, giaDen);
    }
}
