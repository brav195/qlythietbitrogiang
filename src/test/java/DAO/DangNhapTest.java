package DAO;

import Model.TaiKhoan;
import Process.TaiKhoanBUS;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DangNhapTest {

        private static final String EXCEL_PATH = "E:\\TestCase_DangNhap.xlsx";

    TaiKhoanBUS bus = new TaiKhoanBUS();

    private List<String[]> readExcelData() throws Exception {
        List<String[]> data = new ArrayList<>();
        FileInputStream fis = new FileInputStream(EXCEL_PATH);
        Workbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheet("DataTest");
        for (int i = 2; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            data.add(new String[]{
                getCellValue(row.getCell(0)), // Mã TC
                getCellValue(row.getCell(1)), // Username
                getCellValue(row.getCell(2)), // Password
                getCellValue(row.getCell(3))  // Kết quả mong đợi
            });
        }
        wb.close();
        fis.close();
        return data;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING  -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((int) cell.getNumericCellValue());
            default      -> "";
        };
    }

    // TC001 - Đăng nhập đúng Admin
    @Test
    public void TC001_DangNhapDungAdmin() throws Exception {
        String[] d = readExcelData().get(0);
        System.out.println("[" + d[0] + "] user=" + d[1]);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]); // ✅ đúng tên method
        assertNotNull(tk, "TC001: Đăng nhập admin phải thành công");
    }

    // TC002 - Đăng nhập đúng NV
    @Test
    public void TC002_DangNhapDungNV() throws Exception {
        String[] d = readExcelData().get(1);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNotNull(tk, "TC002: Đăng nhập nv01 phải thành công");
    }

    // TC003 - Sai mật khẩu
    @Test
    public void TC003_SaiMatKhau() throws Exception {
        String[] d = readExcelData().get(2);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC003: Sai mật khẩu phải thất bại");
    }

    // TC004 - Sai tên đăng nhập
    @Test
    public void TC004_SaiUsername() throws Exception {
        String[] d = readExcelData().get(3);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC004: Sai username phải thất bại");
    }

    // TC005 - Trống cả 2
    @Test
    public void TC005_TrongCa2Truong() throws Exception {
        String[] d = readExcelData().get(4);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC005: Trường rỗng phải thất bại");
    }

    // TC006 - Trống Username
    @Test
    public void TC006_TrongUsername() throws Exception {
        String[] d = readExcelData().get(5);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC006: Username rỗng phải thất bại");
    }

    // TC007 - Trống Password
    @Test
    public void TC007_TrongPassword() throws Exception {
        String[] d = readExcelData().get(6);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC007: Password rỗng phải thất bại");
    }

    // TC008 - SQL Injection
    @Test
    public void TC008_SQLInjection() throws Exception {
        String[] d = readExcelData().get(7);
        System.out.println("[" + d[0] + "] SQL Injection: " + d[1]);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC008: SQL Injection phải thất bại");
    }

    // TC009 - Sai cả 2
    @Test
    public void TC009_SaiCa2() throws Exception {
        String[] d = readExcelData().get(8);
        TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
        assertNull(tk, "TC009: Sai cả 2 phải thất bại");
    }

    // TC010 - Lặp 3 lần sai
    @Test
    public void TC010_LapNhieuLanSai() throws Exception {
        String[] d = readExcelData().get(9);
        for (int i = 1; i <= 3; i++) {
            TaiKhoan tk = bus.dangNhapTaiKhoan(d[1], d[2]);
            assertNull(tk, "TC010 - Lần " + i + ": Phải thất bại");
            System.out.println("TC010 lần " + i + ": PASS");
        }
    }
}