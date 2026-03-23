package DAO;

import Model.PhieuThue;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PhieuThueDAOTest {

    @Test
    public void testFindAllPhieuThue() throws Exception {
        PhieuThueDAO dao = new PhieuThueDAO();
        List<PhieuThue> list = dao.findAll();

        assertNotNull(list, "Danh sách phiếu thuê không được null");
        assertTrue(list.size() > 0, "Danh sách phải có ít nhất 1 phiếu thuê");

        PhieuThue p = list.get(0);
        assertTrue(p.getMaPhieu() > 0, "Mã phiếu phải > 0");
        assertNotNull(p.getThietBi(), "Thiết bị không được null");
    }

    // ✅ Test 2: Kiểm tra không có phần tử null trong list
    @Test
    public void testDanhSachKhongChuaPhanTuNull() throws Exception {
        PhieuThueDAO dao = new PhieuThueDAO();
        List<PhieuThue> list = dao.findAll();

        for (PhieuThue p : list) {
            assertNotNull(p, "Danh sách chứa phần tử null");
        }
    }

    // ✅ Test 3: Kiểm tra số lượng luôn >= 0
    @Test
    public void testSoLuongPhieuThueHopLe() throws Exception {
        PhieuThueDAO dao = new PhieuThueDAO();
        List<PhieuThue> list = dao.findAll();

        assertTrue(list.size() >= 0, "Size không thể âm");
    }

    // ✅ Test 4: Kiểm tra các phiếu đều có mã hợp lệ
    @Test
    public void testTatCaPhieuCoMaHopLe() throws Exception {
        PhieuThueDAO dao = new PhieuThueDAO();
        List<PhieuThue> list = dao.findAll();

        for (PhieuThue p : list) {
            assertTrue(p.getMaPhieu() > 0, "Tồn tại phiếu có mã không hợp lệ");
        }
    }

    // ✅ Test 5: Kiểm tra trạng thái không null
    @Test
    public void testTrangThaiKhongNull() throws Exception {
        PhieuThueDAO dao = new PhieuThueDAO();
        List<PhieuThue> list = dao.findAll();

        for (PhieuThue p : list) {
            assertNotNull(p.getTrangThai(), "Trạng thái phiếu thuê không được null");
        }
    }
}
