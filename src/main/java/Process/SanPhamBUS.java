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
public class SanPhamBUS {
    SanPhamDAO spdao = new SanPhamDAO();
    
    public List<SanPham> getListSanPham() throws SQLException {
        return spdao.getSanPham();
    }
    
    public String xuLySanPham(SanPham obj, boolean adding) {
        if (obj.getDonGia() < 0) {
            return "Đơn giá phải không được âm!";
        }
        if (obj.getTen().length() > 50) {
            return "Tên sản phẩm không được quá 50 ký tự!";
        }

        try {
            if (adding) {
                spdao.InsertData(obj);
                return "Thêm sản phẩm thành công!";
            } else {
                spdao.EditData(obj);
                return "Cập nhật sản phẩm thành công!";
            }
        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi Thêm/Sửa: " + e.getMessage());
            return "Lỗi CSDL trong quá trình lưu dữ liệu!";
        }
    }
    
    public String xoaSanPham(int maSP) {
        try {
            if (spdao.DeletetData(maSP)) {
                 return "Xoá sản phẩm thành công!";
            }
            return "Không tìm thấy sản phẩm để xoá.";
        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi Xoá: " + e.getMessage());
            return "Lỗi CSDL trong quá trình xoá dữ liệu!";
        }
    }
}