package Process;

import DAO.HoaDonDAO;
import DAO.NhanVienDAO;
import Model.HoaDon;
import Model.KhachHang;
import Model.NhanVien;
import java.sql.SQLException;
import java.util.List;

public class HoaDonBUS {
    private final HoaDonDAO hddao = new HoaDonDAO();
    private final NhanVienDAO nvdao = new NhanVienDAO();
    private final KhachHangBUS khbus = new KhachHangBUS(); // ✅ dùng BUS có sẵn

    public List<HoaDon> getListHoaDon() throws SQLException {
        return hddao.getHoaDon();
    }

    public List<NhanVien> getNhanVien() throws SQLException {
        return nvdao.getNhanVien();
    }

    public List<KhachHang> getKhachHang() throws SQLException {
        return khbus.getKhachHang(); // ✅ đúng tên method
    }

    public String themHoaDon(HoaDon obj) {
        try {
            hddao.InsertData(obj);
            return "Thêm Hoá đơn thành công!";
        } catch (SQLException e) {
            return "Lỗi Thêm Hoá đơn: " + e.getMessage();
        }
    }

    public String xoaHoaDon(int ma) {
        try {
            hddao.DeleteData(ma);
            return "Xoá Hoá đơn thành công!";
        } catch (SQLException e) {
            return "Lỗi Xoá Hoá đơn: " + e.getMessage();
        }
    }
}