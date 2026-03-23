package Model;

import java.util.Date;

public class HoaDon {
    private int maHD;
    private int maNV;
    private int maKH;
    private Date ngayLap;
    private double tongTien;

    // Constructor 1: không tham số
    public HoaDon() {}

    // Constructor 2: đủ 5 tham số - dùng khi đọc từ DB
    public HoaDon(int maHD, int maNV, int maKH, Date ngayLap, double tongTien) {
        this.maHD = maHD;
        this.maNV = maNV;
        this.maKH = maKH;
        this.ngayLap = ngayLap;
        this.tongTien = tongTien < 0 ? 0 : tongTien;
    }

    // Constructor 3: không có maHD - dùng khi tạo mới
    public HoaDon(int maNV, int maKH, Date ngayLap, double tongTien) {
        this.maNV = maNV;
        this.maKH = maKH;
        this.ngayLap = ngayLap;
        this.tongTien = tongTien < 0 ? 0 : tongTien;
    }

    public int getMaHD() { return maHD; }
    public void setMaHD(int maHD) { this.maHD = maHD; }

    public int getMaNV() { return maNV; }
    public void setMaNV(int maNV) { this.maNV = maNV; }

    public int getMaKH() { return maKH; }
    public void setMaKH(int maKH) { this.maKH = maKH; }

    public Date getNgayLap() { return ngayLap; }
    public void setNgayLap(Date ngayLap) { this.ngayLap = ngayLap; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) {
        if (tongTien < 0) throw new IllegalArgumentException("Tong tien khong duoc am");
        this.tongTien = tongTien;
    }
}