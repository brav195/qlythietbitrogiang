package GUI;

import Model.TaiKhoan;

import javax.swing.*;
import java.awt.*;
import java.util.logging.Logger;

public class frmMainQuanLy extends JFrame {
    private static final Logger logger = Logger.getLogger(frmMainQuanLy.class.getName());

    private JLabel lbTenNguoiDung;
    private JLabel lbVaiTro;

    private JButton btnSanPham;
    private JButton btnKhachHang;
    private JButton btnHoaDon;
    private JButton btnNhanVien;
    private JButton btnThongKe;
    private JButton btnDangXuat;
    private JButton btnDangKy;

    private TaiKhoan tk;

    // ✅ Constructor chuẩn: luôn truyền tk (có thể null khi test)
    public frmMainQuanLy(TaiKhoan tk) {
        this.tk = tk;

        initComponents();     // nếu bạn dùng .form (GUI Designer) thì để lại
        initCustomUI();       // build UI custom
        setLocationRelativeTo(null);
    }

    // ✅ Constructor mặc định: gọi về constructor trên để tránh lặp code
    public frmMainQuanLy() {
        this(null);
    }

    private void initCustomUI() {
        setTitle("Hệ thống Quản lý EduSound - Main Form");
        setSize(500, 450);

        // Dọn sạch UI cũ từ initComponents (nếu có) để tránh trùng component
        getContentPane().removeAll();

        getContentPane().setBackground(new Color(242, 242, 242));
        getContentPane().setLayout(null);

        JLabel lbTitle = new JLabel("HỆ THỐNG QUẢN LÝ EDUSOUND");
        lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbTitle.setForeground(new Color(50, 150, 255));
        lbTitle.setBounds(110, 10, 300, 30);
        add(lbTitle);

        JLabel lbUser = new JLabel("Người dùng:");
        lbUser.setBounds(30, 60, 100, 25);
        add(lbUser);

        // ✅ CHỐNG NULL: nếu tk null thì hiển thị "Chưa đăng nhập"
        String tenDN = (tk != null && tk.getTenDangNhap() != null) ? tk.getTenDangNhap() : "Chưa đăng nhập";
        lbTenNguoiDung = new JLabel(tenDN);
        lbTenNguoiDung.setForeground(Color.BLUE);
        lbTenNguoiDung.setBounds(120, 60, 300, 25);
        add(lbTenNguoiDung);

        JLabel lbRoleText = new JLabel("Vai trò:");
        lbRoleText.setBounds(30, 90, 100, 25);
        add(lbRoleText);

        String vaiTro = (tk != null && tk.getVaiTro() != null) ? tk.getVaiTro() : "N/A";
        lbVaiTro = new JLabel(vaiTro);
        lbVaiTro.setForeground(Color.RED);
        lbVaiTro.setBounds(120, 90, 300, 25);
        add(lbVaiTro);

        btnSanPham = new JButton("Quản lý Sản phẩm");
        btnSanPham.setBounds(150, 140, 200, 35);
        add(btnSanPham);

        btnKhachHang = new JButton("Quản lý Cho thuê");
        btnKhachHang.setBounds(150, 185, 200, 35);
        add(btnKhachHang);

        btnHoaDon = new JButton("Kiểm tra & cập nhật tình hình");
        btnHoaDon.setBounds(150, 230, 200, 35);
        add(btnHoaDon);

        btnNhanVien = new JButton("Quản lý Nhân viên");
        btnNhanVien.setBounds(150, 275, 200, 35);
        add(btnNhanVien);

        btnThongKe = new JButton("Thống kê - Báo cáo");
        btnThongKe.setBounds(150, 320, 200, 35);
        add(btnThongKe);

        btnDangKy = new JButton("Đăng ký");
        btnDangKy.setBounds(30, 360, 100, 30);
        add(btnDangKy);

        btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.setBounds(370, 360, 100, 30);
        add(btnDangXuat);

        // ========== SỰ KIỆN NÚT ==========
        btnSanPham.addActionListener(e -> new Frm3SanPham().setVisible(true));
        btnKhachHang.addActionListener(e -> new FrmQLChoThue().setVisible(true));
        btnHoaDon.addActionListener(e -> new FrmKiemTraCapNhatTinhTrang().setVisible(true));
        btnNhanVien.addActionListener(e -> new FrmQLNhanVien().setVisible(true));
        btnThongKe.addActionListener(e -> new frmThongKe().setVisible(true));

        btnDangXuat.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn muốn đăng xuất?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                new Frm1DangNhap().setVisible(true);
                dispose();
            }
        });

        btnDangKy.addActionListener(e -> new Frm0DangKy().setVisible(true));

        // Refresh UI
        revalidate();
        repaint();
    }

    // ✅ main để bấm ▶ chạy ngay file này (TEST UI)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Không dùng setter để khỏi lỗi "cannot find symbol"
            // Chạy test với tk = null (UI sẽ tự hiện "Chưa đăng nhập")
            new frmMainQuanLy(null).setVisible(true);
        });
    }

    // ========== GUI Designer stub ==========
    // Nếu bạn dùng IntelliJ GUI Designer, hàm này sẽ được generate.
    // Nếu bạn không dùng, vẫn OK để trống.
    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}
