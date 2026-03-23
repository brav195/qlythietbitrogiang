/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Trinh
 */
public class CTHoaDon {
    int mahd, masp, soluong;
    double dongia, thanhtien;

    public CTHoaDon() {}

    public CTHoaDon(int mahd, int masp, int soluong, double dongia) {
        this.mahd = mahd;
        this.masp = masp;
        this.soluong = soluong;
        this.dongia = dongia;
        this.thanhtien = soluong * dongia;
    }

    // Getter cũ giữ nguyên
    public int getMaHD() { return mahd; }
    public int getMaSP() { return masp; }
    public int getSoLuong() { return soluong; }
    public double getDonGia() { return dongia; }
    public double getThanhTien() { return thanhtien; }

    // ✅ Thêm setters còn thiếu
    public void setMaHD(int mahd) { this.mahd = mahd; }
    public void setMaSP(int masp) { this.masp = masp; }
    public void setSoLuong(int soluong) {
        this.soluong = soluong;
        this.thanhtien = this.soluong * this.dongia; // tự cập nhật thanhTien
    }
    public void setDonGia(double dongia) {
        this.dongia = dongia;
        this.thanhtien = this.soluong * this.dongia; // tự cập nhật thanhTien
    }
}
