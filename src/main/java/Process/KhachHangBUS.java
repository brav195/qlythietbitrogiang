/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import DAO.KhachHangDAO;
import Model.KhachHang;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Trinh
 */
public class KhachHangBUS {
    KhachHangDAO khdao = new KhachHangDAO();
    
    public List<KhachHang> getKhachHang() throws SQLException {
        return khdao.getKhachHang();
    }
    
    public String xoaKhachHang(int ma) {
        try {
            khdao.DeletetData(ma);
        }
        catch (SQLException e) {
            return "Xoá Khách hàng thất bại!";
        }
        return "Xoá Khách hàng thành công!";
    }
    
    public String xuLyKhachHang(KhachHang obj, boolean adding) {
        if (obj.getTen().isEmpty() || obj.getSdt().isEmpty() || obj.getDiachi().isEmpty()) {
            return "Vui lòng nhập đầy đủ thông tin.";
        }
        if (obj.getTen().length() > 50) {
            return "Tên không được vượt quá 50 ký tự.";
        }
        if (obj.getSdt().length() > 10) {
            return "SDT không vượt quá 10 số.";
        }
        if (obj.getDiachi().length() > 100) {
            return "Địa chỉ không vượt quá 100 ký tự.";
        }
        try {
            if (adding) {
                khdao.InsertData(obj);
                return "Thêm khách hàng thành công!";
            }
            else {
                khdao.EditData(obj);
                return "Sửa khách hàng thành công!";
            }
        }
        catch (SQLException e) {
            System.err.println("Lỗi khi Thêm/Sửa: " + e.getMessage());
            return "Lỗi khi lưu dữ liệu!";
        }
    }
}
