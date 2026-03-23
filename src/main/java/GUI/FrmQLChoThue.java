package GUI;

import DAO.PhieuThueDAO;
import Model.PhieuThue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public final class FrmQLChoThue extends JFrame {

    private final DefaultTableModel model;

    // DAO
    private final PhieuThueDAO dao = new PhieuThueDAO();

    // Form fields
    private final JTextField tfMaPhieu = new JTextField();
    private final JComboBox<String> cboThietBi = new JComboBox<>();
    private final JSpinner spSoLuong = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
    private final JTextField tfNguoiThue = new JTextField();
    private final JTextField tfNgayThue = new JTextField();
    private final JTextField tfNgayTra = new JTextField(); // đang dùng như "ngày trả dự kiến"
    private final JComboBox<String> cboTrangThai = new JComboBox<>(new String[]{"Đang thuê", "Đã trả"});

    // Buttons
    private final JButton btnThem = new JButton("Thêm");
    private final JButton btnSua = new JButton("Sửa");
    private final JButton btnXoa = new JButton("Xoá");
    private final JButton btnLuu = new JButton("Lưu");
    private final JButton btnKLuu = new JButton("K.Lưu");
    private final JButton btnThoat = new JButton("Thoát");

    private final JTable tblPhieuThue;

    // Mode
    private boolean themMoi = true;   // true = thêm, false = sửa
    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_LOCAL_DATE; // yyyy-MM-dd

    public FrmQLChoThue() {
        setTitle("Quản lý Cho thuê");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        setSize(640, 560);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(242, 242, 242));
        setLayout(null);

        JLabel lbTitle = new JLabel("DANH SÁCH CHO THUÊ", SwingConstants.CENTER);
        lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbTitle.setForeground(new Color(50, 150, 255));
        lbTitle.setBounds(0, 10, 640, 30);
        add(lbTitle);

        // Panel nhập liệu
        JPanel pnForm = new JPanel(null);
        pnForm.setBackground(new Color(232, 232, 232));
        pnForm.setBounds(30, 55, 580, 230);
        pnForm.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 255)));
        add(pnForm);

        int xL = 20, xF = 170, wF = 380, h = 26;
        int y = 18, gap = 26;

        // Mã phiếu
        pnForm.add(label("Mã phiếu thuê:", xL, y));
        tfMaPhieu.setBounds(xF, y, 140, h);
        tfMaPhieu.setEnabled(false);
        tfMaPhieu.setText("Auto");
        pnForm.add(tfMaPhieu);

        // Thiết bị
        y += gap + 8;
        pnForm.add(label("Thiết bị:", xL, y));
        cboThietBi.setBounds(xF, y, wF, h);
        pnForm.add(cboThietBi);

        // Số lượng
        y += gap + 8;
        pnForm.add(label("Số lượng thuê:", xL, y));
        spSoLuong.setBounds(xF, y, 140, h);
        pnForm.add(spSoLuong);

        // Người thuê
        y += gap + 8;
        pnForm.add(label("Người thuê:", xL, y));
        tfNguoiThue.setBounds(xF, y, wF, h);
        pnForm.add(tfNguoiThue);

        // Ngày thuê
        y += gap + 8;
        pnForm.add(label("Ngày thuê (yyyy-MM-dd):", xL, y));
        tfNgayThue.setBounds(xF, y, 140, h);
        pnForm.add(tfNgayThue);

        // Ngày trả dự kiến
        y += gap + 8;
        pnForm.add(label("Ngày trả dự kiến:", xL, y));
        tfNgayTra.setBounds(xF, y, 140, h);
        pnForm.add(tfNgayTra);

        // Trạng thái
        pnForm.add(label("Trạng thái phiếu:", 330, tfNgayTra.getY()));
        cboTrangThai.setBounds(450, tfNgayTra.getY(), 100, h);
        pnForm.add(cboTrangThai);

        // Panel nút
        JPanel pnBtn = new JPanel(null);
        pnBtn.setBackground(new Color(232, 232, 232));
        pnBtn.setBounds(30, 295, 580, 55);
        pnBtn.setBorder(BorderFactory.createLineBorder(new Color(255, 235, 200)));
        add(pnBtn);

        styleBtn(btnThem);
        styleBtn(btnSua);
        styleBtn(btnXoa);
        styleBtn(btnLuu);
        styleBtn(btnKLuu);
        styleBtn(btnThoat);

        int bx = 20, by = 12, bw = 90, bh = 30, bGap = 18;
        btnThem.setBounds(bx, by, bw, bh); bx += bw + bGap;
        btnSua.setBounds(bx, by, bw, bh);  bx += bw + bGap;
        btnXoa.setBounds(bx, by, bw, bh);  bx += bw + bGap;
        btnLuu.setBounds(bx, by, bw, bh);  bx += bw + bGap;
        btnKLuu.setBounds(bx, by, bw, bh);

        pnBtn.add(btnThem);
        pnBtn.add(btnSua);
        pnBtn.add(btnXoa);
        pnBtn.add(btnLuu);
        pnBtn.add(btnKLuu);

        // Table
        model = new DefaultTableModel(
                new Object[]{"Mã phiếu", "Thiết bị", "SL", "Người thuê", "Ngày thuê", "Ngày trả", "Trạng thái"}, 0
        ) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };

        tblPhieuThue = new JTable(model);
        tblPhieuThue.setRowHeight(22);
        tblPhieuThue.setBackground(new Color(204, 255, 204));
        JScrollPane sp = new JScrollPane(tblPhieuThue);
        sp.setBounds(30, 360, 580, 150);
        add(sp);

        btnThoat.setBounds(275, 520, 90, 30);
        add(btnThoat);

        // Data demo: danh sách thiết bị
        seedThietBi();

        // Default values
        tfNgayThue.setText(LocalDate.now().format(DF));
        cboTrangThai.setSelectedItem("Đang thuê");

        // Set trạng thái ban đầu
        setKhoaField(true);
        setButton(true);

        // ✅ LOAD dữ liệu từ DB lên table
        loadTableFromDB();

        // Events
        tblPhieuThue.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            fillFromSelectedRow();
        });

        btnThem.addActionListener(e -> onThem());
        btnSua.addActionListener(e -> onSua());
        btnXoa.addActionListener(e -> onXoa());
        btnLuu.addActionListener(e -> onLuu());
        btnKLuu.addActionListener(e -> onKLuu());
        btnThoat.addActionListener(e -> dispose());
    }

    private JLabel label(String text, int x, int y) {
        JLabel lb = new JLabel(text);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lb.setForeground(new Color(90, 90, 90));
        lb.setBounds(x, y, 190, 26);
        return lb;
    }

    private void styleBtn(JButton b) {
        b.setBackground(new Color(132, 172, 255));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
    }

    private void seedThietBi() {
        cboThietBi.addItem("Micro trợ giảng");
        cboThietBi.addItem("Loa trợ giảng");
        cboThietBi.addItem("Máy chiếu mini");
        cboThietBi.addItem("Bút trình chiếu");
    }

    private void setKhoaField(boolean khoa) {
        cboThietBi.setEnabled(!khoa);
        spSoLuong.setEnabled(!khoa);
        tfNguoiThue.setEnabled(!khoa);
        tfNgayThue.setEnabled(!khoa);
        tfNgayTra.setEnabled(!khoa);
        cboTrangThai.setEnabled(!khoa);
    }

    private void setButton(boolean macDinh) {
        btnThem.setEnabled(macDinh);
        btnSua.setEnabled(false);
        btnXoa.setEnabled(false);
        btnLuu.setEnabled(!macDinh);
        btnKLuu.setEnabled(!macDinh);
    }

    private void setNull() {
        tfMaPhieu.setText("Auto");
        cboThietBi.setSelectedIndex(0);
        spSoLuong.setValue(1);
        tfNguoiThue.setText("");
        tfNgayThue.setText(LocalDate.now().format(DF));
        tfNgayTra.setText("");
        cboTrangThai.setSelectedItem("Đang thuê");
    }

    // ✅ Load table từ DB
    private void loadTableFromDB() {
        try {
            model.setRowCount(0);
            List<PhieuThue> list = dao.findAll();
            for (PhieuThue p : list) {
                model.addRow(new Object[]{
                        "PT" + String.format("%03d", p.getMaPhieu()),
                        p.getThietBi(),
                        p.getSoLuong(),
                        p.getNguoiThue(),
                        p.getNgayThue(),
                        p.getNgayTraDuKien(), // đang map vào "Ngày trả"
                        p.getTrangThai()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi load DB: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void fillFromSelectedRow() {
        int row = tblPhieuThue.getSelectedRow();
        if (row < 0) return;

        tfMaPhieu.setText(String.valueOf(model.getValueAt(row, 0)));
        cboThietBi.setSelectedItem(String.valueOf(model.getValueAt(row, 1)));
        spSoLuong.setValue(Integer.parseInt(String.valueOf(model.getValueAt(row, 2))));
        tfNguoiThue.setText(String.valueOf(model.getValueAt(row, 3)));
        tfNgayThue.setText(String.valueOf(model.getValueAt(row, 4)));

        Object vNgayTra = model.getValueAt(row, 5);
        tfNgayTra.setText(vNgayTra == null ? "" : String.valueOf(vNgayTra));

        cboTrangThai.setSelectedItem(String.valueOf(model.getValueAt(row, 6)));

        setKhoaField(true);
        setButton(true);
        btnSua.setEnabled(true);
        btnXoa.setEnabled(true);
    }

    private void onThem() {
        themMoi = true;
        tblPhieuThue.clearSelection();
        setNull();
        setKhoaField(false);
        setButton(false);
        tfNguoiThue.requestFocus();
    }

    private void onSua() {
        if (tblPhieuThue.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Chọn 1 phiếu để sửa.");
            return;
        }
        themMoi = false;
        setKhoaField(false);
        setButton(false);
        btnXoa.setEnabled(false);
        btnSua.setEnabled(false);
    }

    private int getMaPhieuIntFromText(String text) {
        // "PT001" -> 1 ; hoặc "1" -> 1
        String onlyNum = text.replaceAll("[^0-9]", "");
        return onlyNum.isEmpty() ? 0 : Integer.parseInt(onlyNum);
    }

    private void onXoa() {
        int row = tblPhieuThue.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn 1 phiếu để xoá.");
            return;
        }
        String maText = String.valueOf(model.getValueAt(row, 0));
        int maPhieu = getMaPhieuIntFromText(maText);

        int c = JOptionPane.showConfirmDialog(this, "Bạn muốn xoá phiếu " + maText + " ?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            try {
                dao.delete(maPhieu);
                JOptionPane.showMessageDialog(this, "Xoá phiếu thuê thành công.");
                loadTableFromDB();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Xoá thất bại: " + e.getMessage());
                e.printStackTrace();
            }
            setNull();
            setButton(true);
            setKhoaField(true);
            tblPhieuThue.clearSelection();
        }
    }

    private void onLuu() {
        String nguoiThue = tfNguoiThue.getText().trim();
        if (nguoiThue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Người thuê không được để trống.");
            tfNguoiThue.requestFocus();
            return;
        }

        int sl = (int) spSoLuong.getValue();
        if (sl <= 0) {
            JOptionPane.showMessageDialog(this, "Số lượng phải > 0.");
            return;
        }

        String ngayThueTxt = tfNgayThue.getText().trim();
        String ngayTraTxt = tfNgayTra.getText().trim();
        try {
            LocalDate.parse(ngayThueTxt, DF);
            if (!ngayTraTxt.isEmpty()) LocalDate.parse(ngayTraTxt, DF);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ngày phải theo định dạng yyyy-MM-dd (ví dụ 2026-01-12).");
            return;
        }

        String thietBi = String.valueOf(cboThietBi.getSelectedItem());
        String trangThai = String.valueOf(cboTrangThai.getSelectedItem());

        // Map sang Model.PhieuThue
        PhieuThue p = new PhieuThue();
        p.setThietBi(thietBi);
        p.setSoLuong(sl);
        p.setNguoiThue(nguoiThue);
        p.setNgayThue(java.sql.Date.valueOf(ngayThueTxt));
        p.setNgayTraDuKien(ngayTraTxt.isEmpty() ? null : java.sql.Date.valueOf(ngayTraTxt));
        p.setNgayTraThucTe(null);
        p.setTrangThai(trangThai);

        try {
            if (themMoi) {
                dao.insert(p);
                JOptionPane.showMessageDialog(this, "Thêm phiếu thuê thành công (đã lưu DB).");
            } else {
                int row = tblPhieuThue.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Chọn 1 phiếu để lưu sửa.");
                    return;
                }
                int maPhieu = getMaPhieuIntFromText(tfMaPhieu.getText());
                p.setMaPhieu(maPhieu);

                dao.update(p);
                JOptionPane.showMessageDialog(this, "Sửa phiếu thuê thành công (đã lưu DB).");
            }

            loadTableFromDB();
            setNull();
            setKhoaField(true);
            setButton(true);
            tblPhieuThue.clearSelection();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi lưu DB: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void onKLuu() {
        tblPhieuThue.clearSelection();
        setNull();
        setButton(true);
        setKhoaField(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmQLChoThue().setVisible(true));
    }
}
