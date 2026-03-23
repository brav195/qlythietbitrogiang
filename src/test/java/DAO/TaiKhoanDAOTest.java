package DAO;

import Model.TaiKhoan;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaiKhoanDAOTest {

    // 🧪 Test đăng nhập thành công
    @Test
    public void testDangNhapThanhCong() throws Exception {
        TaiKhoanDAO dao = new TaiKhoanDAO();

        // ⚠️ Đảm bảo trong DB đã có user này trước
        TaiKhoan tk = dao.dangNhap("admin", "12345");

        assertNotNull(tk, "Đăng nhập thành công phải trả về tài khoản");
        assertEquals("admin", tk.getTenDangNhap());
    }

    // 🧪 Test đăng nhập sai mật khẩu
    @Test
    public void testDangNhapSaiMatKhau() throws Exception {
        TaiKhoanDAO dao = new TaiKhoanDAO();

        TaiKhoan tk = dao.dangNhap("admin", "saimatkhau");

        assertNull(tk, "Sai mật khẩu phải trả về null");
    }

    // 🧪 Test kiểm tra username đã tồn tại
    @Test
    public void testCheckTrungUserTonTai() throws Exception {
        TaiKhoanDAO dao = new TaiKhoanDAO();

        boolean exists = dao.checkTrungUser("admin");

        assertTrue(exists, "Username 'admin' phải tồn tại trong DB");
    }

    // 🧪 Test kiểm tra username chưa tồn tại
    @Test
    public void testCheckTrungUserKhongTonTai() throws Exception {
        TaiKhoanDAO dao = new TaiKhoanDAO();

        boolean exists = dao.checkTrungUser("user_khong_ton_tai_999");

        assertFalse(exists, "Username không tồn tại phải trả về false");
    }

    // 🧪 Test lấy danh sách tài khoản
    @Test
    public void testGetTaiKhoan() throws Exception {
        TaiKhoanDAO dao = new TaiKhoanDAO();

        var list = dao.getTaiKhoan();

        assertNotNull(list, "Danh sách tài khoản không được null");
        assertTrue(list.size() > 0, "Danh sách phải có ít nhất 1 tài khoản");
    }
}
