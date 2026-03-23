/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Trinh
 */
public class KhachHang {
    private int ma;
    private String ten;
    private String sdt;
    private String diachi;
    
    public KhachHang() {}
    
    public KhachHang (int ma, String ten) {
        this.ten = ten;
        this.ma = ma;
    }
    
    public KhachHang (String ten, String sdt, String diachi) {
        this.ten = ten;
        this.sdt = sdt;
        this.diachi = diachi;
    }
    
    public KhachHang (int ma, String ten, String sdt, String diachi) {
        this.ten = ten;
        this.sdt = sdt;
        this.diachi = diachi;
        this.ma = ma;
    }
    
    public int getMa() { return ma; }
    public String getTen() { return ten; }
    public String getSdt() { return sdt; }
    public String getDiachi() { return diachi; }
}
