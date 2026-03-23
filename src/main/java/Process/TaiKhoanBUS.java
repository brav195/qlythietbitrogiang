/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import DAO.TaiKhoanDAO;
import Model.TaiKhoan;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Trinh
 */
public class TaiKhoanBUS {
    private TaiKhoanDAO tkdao = new TaiKhoanDAO();
    
    public String dangKyTaiKhoan(String user, String pass, String confirm, int id, String role) {
        if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            return "Vui lòng nhập đầy đủ thông tin!";
        }
        if (user.length() < 4) {
            return "Tài khoản tối thiểu 4 ký tự!";
        }
        if (pass.length() < 6) {
            return "Mật khẩu tối thiểu 6 ký tự!";
        }
        if (!pass.equals(confirm)) {
            return "Mật khẩu xác nhận không khớp!";
        }
        
        try {
            if (tkdao.checkTrungUser(user)) {
                return "Tên đăng nhập đã tồn tại!";
            }
            if (tkdao.checkTrungTK(id)) {
                return "Nhân Viên này đã có tài khoản!";
            }

            TaiKhoan tk = new TaiKhoan(user, MaHoaMK.md5(pass), id, role);

            if (tkdao.dangKy(tk)) {
                return "OK";
            }
        } 
        catch (SQLException ex) {
            return "Lỗi CSDL: " + ex.getMessage();
        }
        return "Đăng ký tài khoản thất bại!";
    }
    
    
public TaiKhoan dangNhapTaiKhoan(String user, String pass) {
    try {
        return tkdao.dangNhap(user, pass);
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return null;
}



    
    public List<TaiKhoan> getTaiKhoan() throws SQLException {
        return tkdao.getTaiKhoan();
    }
    
    public String xoaTaiKhoan (int ma) {
        try {
            tkdao.DeleteTK(ma);
        }
        catch(SQLException e) {
            return "Xoá tài khoản thất bại!";
        }
        return "Xoá tài khoản thành công";
    }
}
