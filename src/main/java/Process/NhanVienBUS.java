/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import DAO.NhanVienDAO;
import Model.NhanVien;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Trinh
 */
public class NhanVienBUS {
    NhanVienDAO nvdao = new NhanVienDAO();
    
    public List<NhanVien> getNhanVien() throws SQLException {
        return nvdao.getNhanVien();
    }
    
    public String xoaNhanVien(int ma) {
        try {
            nvdao.DeletetData(ma);
        }
        catch (SQLException e) {
            return "Xoá Nhân viên thất bại!";
        }
        return "Xoá Nhân viên thành công!";
    }
    
    public String xuLyNhanVien(NhanVien obj, boolean adding) {
        if (obj.getTen().isEmpty() || obj.getSdt().isEmpty()) {
            return "Vui lòng nhập đầy đủ thông tin.";
        }
        if (obj.getTen().length() > 50) {
            return "Tên không được vượt quá 50 ký tự.";
        }
        if (obj.getSdt().length() > 10) {
            return "SDT không vượt quá 10 số.";
        }

        try {
            if (adding) {
                nvdao.InsertData(obj);
                return "Thêm nhân viên thành công!";
            }
            else {
                nvdao.EditData(obj);
                return "Sửa nhân viên thành công!";
            }
        }
        catch (SQLException e) {
            System.err.println("Lỗi khi Thêm/Sửa: " + e.getMessage());
            return "Lỗi khi lưu dữ liệu!";
        }
    }
}
