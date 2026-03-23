/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import DAO.CTHoaDonDAO;
import DAO.HoaDonDAO;
import DAO.SanPhamDAO;
import Model.CTHoaDon;
import Model.SanPham;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Trinh
 */
public class CTHoaDonBUS {
    CTHoaDonDAO cthddao = new CTHoaDonDAO();
    SanPhamDAO spdao = new SanPhamDAO();
    HoaDonDAO hddao = new HoaDonDAO();
    
    public List<CTHoaDon> getCTHDByMa(int ma) throws SQLException {
        return cthddao.getCTHoaDonByMaHD(ma);
    }
    
    
    public double getDonGia(int ma) throws SQLException {
        return spdao.getDonGia(ma);
    }
    
    public String xoaSPHD (int mahd, int masp) {
        try {
            cthddao.DeleteData(mahd, masp);
            hddao.updateTongTien(mahd);
        }
        catch (SQLException e) {
            return "Xoá Sản phẩm trong hoá đơn thất bại!";
        }
        return "Xoá Sản phẩm trong hoá đơn thành công!";
    }
    
    public String KiemTraSL(int newSL, int oldSL, int ma, boolean add) {
        try {
            int soluongton = spdao.getSoLuong(ma);
            int slThuc;
            if (add) {
                slThuc = soluongton;
            }
            else {
                slThuc = soluongton + oldSL;
            }
            if (slThuc < newSL) {
                return "Sản phẩm chỉ có số lượng " + slThuc + ".";
            }
  
        }
        catch(SQLException e) {
            return "Lỗi lấy số lượng";
        }
        return "OK";
    }
    
    public String xuLySPHD(CTHoaDon cthd, int oldSL, int mahd, boolean adding) {
        try {
            if (adding) {
                cthddao.InsertData(cthd);
                hddao.updateTongTien(mahd);
                return "Thêm sản phầm vào hoá đơn thành công!";
            }
            else {
                cthddao.UpdateData(cthd, oldSL);
                hddao.updateTongTien(mahd);
                return "Cập nhật sản phẩm trong hoá đơn thành công!";
            }
        }
        catch(SQLException e) {
            return "Lỗi Thêm/Sửa sản phẩm!" + e.getMessage();
        }
    }
    
    public double getTongTien(int ma) {
        try {
           hddao.updateTongTien(ma);
           return hddao.getTongTien(ma);
        }
        catch(SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
