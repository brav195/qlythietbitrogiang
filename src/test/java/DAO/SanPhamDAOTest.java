package DAO;

import Model.SanPham;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SanPhamDAOTest {

    @Test
    public void testGetSanPham_NotNull() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();
        List<SanPham> list = dao.getSanPham();

        assertNotNull(list, "Danh sách sản phẩm không được null");
    }

    @Test
    public void testInsertSanPham_Success() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();

        SanPham sp = new SanPham(0, "SP_TEST_JUNIT", 9999, 5);
        boolean result = dao.InsertData(sp);

        assertTrue(result, "Thêm sản phẩm phải thành công");
    }

    @Test
    public void testEditSanPham_FailIfNotExist() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();

        SanPham sp = new SanPham(999999, "SP_KHONG_TON_TAI", 1000, 1);
        boolean result = dao.EditData(sp);

        assertFalse(result, "Sửa sản phẩm không tồn tại phải thất bại");
    }

    @Test
    public void testGetDonGia() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();

        double gia = dao.getDonGia(1); // giả sử MaSP = 1 tồn tại
        assertTrue(gia >= 0, "Đơn giá phải >= 0");
    }

    @Test
    public void testGetSoLuong() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();

        int sl = dao.getSoLuong(1); // giả sử MaSP = 1 tồn tại
        assertTrue(sl >= 0, "Số lượng phải >= 0");
    }

    @Test
    public void testGetSPByTen() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();

        List<SanPham> list = dao.getSPByTen("SP_TEST_JUNIT");

        assertNotNull(list, "Tìm theo tên không được null");
    }

    @Test
    public void testGetSPByGia() throws Exception {
        SanPhamDAO dao = new SanPhamDAO();

        List<SanPham> list = dao.getSPByGia(0, 100000);

        assertNotNull(list, "Tìm theo giá không được null");
    }
}
