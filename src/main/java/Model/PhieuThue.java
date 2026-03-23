package Model;

import java.sql.Date;

public class PhieuThue {
    private int maPhieu;
    private String thietBi;
    private int soLuong;
    private String nguoiThue;
    private Date ngayThue;
    private Date ngayTraDuKien;
    private Date ngayTraThucTe;
    private String trangThai;

    public PhieuThue() {}

    // Constructor dùng khi thêm mới (chưa có mã)
    public PhieuThue(String thietBi, int soLuong, String nguoiThue,
                     Date ngayThue, Date ngayTraDuKien, Date ngayTraThucTe, String trangThai) {
        this.thietBi = thietBi;
        this.soLuong = soLuong;
        this.nguoiThue = nguoiThue;
        this.ngayThue = ngayThue;
        this.ngayTraDuKien = ngayTraDuKien;
        this.ngayTraThucTe = ngayTraThucTe;
        this.trangThai = trangThai;
    }

    // Constructor dùng khi load từ DB (có mã)
    public PhieuThue(int maPhieu, String thietBi, int soLuong, String nguoiThue,
                     Date ngayThue, Date ngayTraDuKien, Date ngayTraThucTe, String trangThai) {
        this.maPhieu = maPhieu;
        this.thietBi = thietBi;
        this.soLuong = soLuong;
        this.nguoiThue = nguoiThue;
        this.ngayThue = ngayThue;
        this.ngayTraDuKien = ngayTraDuKien;
        this.ngayTraThucTe = ngayTraThucTe;
        this.trangThai = trangThai;
    }

    // ===== Getter / Setter =====
    public int getMaPhieu() {
        return maPhieu;
    }

    public void setMaPhieu(int maPhieu) {
        this.maPhieu = maPhieu;
    }

    public String getThietBi() {
        return thietBi;
    }

    public void setThietBi(String thietBi) {
        this.thietBi = thietBi;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getNguoiThue() {
        return nguoiThue;
    }

    public void setNguoiThue(String nguoiThue) {
        this.nguoiThue = nguoiThue;
    }

    public Date getNgayThue() {
        return ngayThue;
    }

    public void setNgayThue(Date ngayThue) {
        this.ngayThue = ngayThue;
    }

    public Date getNgayTraDuKien() {
        return ngayTraDuKien;
    }

    public void setNgayTraDuKien(Date ngayTraDuKien) {
        this.ngayTraDuKien = ngayTraDuKien;
    }

    public Date getNgayTraThucTe() {
        return ngayTraThucTe;
    }

    public void setNgayTraThucTe(Date ngayTraThucTe) {
        this.ngayTraThucTe = ngayTraThucTe;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}
