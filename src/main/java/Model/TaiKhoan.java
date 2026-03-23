/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Trinh
 */
public class TaiKhoan {
    private String tenDangNhap;
    private String matKhau;
    private int maNV;
    private String vaiTro;
    
    public TaiKhoan() {}
    
    public TaiKhoan(String tenDangNhap, String matKhau, String vaiTro) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.vaiTro = vaiTro;
    }

    public TaiKhoan(String tenDangNhap, String matKhau, int maNV, String vaiTro) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.maNV = maNV;
        this.vaiTro = vaiTro;
    }

    public String getTenDangNhap() { return tenDangNhap; }
    public String getMatKhau() { return matKhau; }
    public int getMaNV() { return maNV; }
    public String getVaiTro() { return vaiTro; }
}
