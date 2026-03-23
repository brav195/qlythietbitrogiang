/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Trinh
 */
public class SanPham {
    private int ma;
    private String ten;
    private double dongia;
    private int soluong;
    
    public SanPham() {}
    
    public SanPham (String ten, double dongia, int soluong) {
        this.ten = ten;
        this.dongia = dongia;
        this.soluong = soluong;
    }
    
    public SanPham (int ma, String ten, double dongia, int soluong) {
        this.ten = ten;
        this.dongia = dongia;
        this.soluong = soluong;
        this.ma = ma;
    }
    
    public int getMa() { return ma; }
    public String getTen() { return ten; }
    public double getDonGia() { return dongia; }
    public int getSoLuong() { return soluong; }
    
    public void setMa(int ma) { this.ma = ma; }
}
