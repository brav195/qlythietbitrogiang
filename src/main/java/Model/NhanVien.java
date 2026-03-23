/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Trinh
 */
public class NhanVien {
    private int ma;
    private String ten;
    private String sdt;
    private String chucvu;
    
    public NhanVien() {}
    
    public NhanVien (int ma, String ten) {
        this.ten = ten;
        this.ma = ma;
    }
    
    public NhanVien (String ten, String sdt, String chucvu) {
        this.ten = ten;
        this.sdt = sdt;
        this.chucvu = chucvu;
    }
    
    public NhanVien (int ma, String ten, String sdt, String chucvu) {
        this.ten = ten;
        this.sdt = sdt;
        this.chucvu = chucvu;
        this.ma = ma;
    }
    
    public int getMa() { return ma; }
    public String getTen() { return ten; }
    public String getSdt() { return sdt; }
    public String getChucvu() { return chucvu; }
    
    public void setMa(int ma) { this.ma = ma; }
}
