package DAO;

import Model.HoaDon;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class HoaDonTest {

    // Test 1: tongTien đúng với constructor đầy đủ
    @Test
    public void testTongTienHopLe() {
        HoaDon hd = new HoaDon(1, 2, new Date(), 500000);
        assertEquals(500000, hd.getTongTien(), 0.01);
    }

    // Test 2: tongTien = 0
    @Test
    public void testTongTienBangKhong() {
        HoaDon hd = new HoaDon(1, 2, new Date(), 0);
        assertEquals(0, hd.getTongTien(), 0.01);
    }

    // Test 3: tongTien âm → không hợp lệ
    @Test
    public void testTongTienAm() {
        HoaDon hd = new HoaDon(1, 2, new Date(), -100);
        assertTrue(hd.getTongTien() >= 0, "Tong tien khong duoc am");
    }

    // Test 4: maNV được gán đúng
    @Test
    public void testMaNV() {
        HoaDon hd = new HoaDon(1, 99, new Date(), 300000);
        assertEquals(99, hd.getMaNV());
    }
}