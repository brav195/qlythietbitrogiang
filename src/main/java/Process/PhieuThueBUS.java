package Process;

import DAO.PhieuThueDAO;
import Model.PhieuThue;
import java.util.List;

public class PhieuThueBUS {
    private final PhieuThueDAO dao = new PhieuThueDAO();

    public List<PhieuThue> getDanhSachPhieuThue() throws Exception {
        return dao.findAll();
    }

    public String themPhieuThue(PhieuThue p) {
        try {
            dao.insert(p);
            return "Thêm phiếu thuê thành công!";
        } catch (Exception e) {
            return "Thêm thất bại: " + e.getMessage();
        }
    }

    public String suaPhieuThue(PhieuThue p) {
        try {
            dao.update(p);
            return "Sửa phiếu thuê thành công!";
        } catch (Exception e) {
            return "Sửa thất bại: " + e.getMessage();
        }
    }

    public String xoaPhieuThue(int maPhieu) {
        try {
            dao.delete(maPhieu);
            return "Xóa phiếu thuê thành công!";
        } catch (Exception e) {
            return "Xóa thất bại: " + e.getMessage();
        }
    }
}
