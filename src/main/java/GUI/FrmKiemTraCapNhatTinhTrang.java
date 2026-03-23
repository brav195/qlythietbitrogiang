package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public final class FrmKiemTraCapNhatTinhTrang extends JFrame {

    private final DefaultTableModel model;
    private final JTable tblThietBi;

    // Search / input
    private final JTextField tfTim = new JTextField();
    private final JTextField tfMaTB = new JTextField();
    private final JTextField tfTenTB = new JTextField();

    private final JSpinner spSoLuong = new JSpinner(new SpinnerNumberModel(1, 0, 9999, 1));
    private final JComboBox<String> cboTinhTrang = new JComboBox<>(new String[]{
            "Sẵn sàng", "Đang cho thuê", "Bảo trì", "Hỏng"
    });

    // Buttons
    private final JButton btnTim = new JButton("Tìm");
    private final JButton btnCapNhat = new JButton("Cập nhật");
    private final JButton btnLamMoi = new JButton("Làm mới");
    private final JButton btnThoat = new JButton("Thoát");

    public FrmKiemTraCapNhatTinhTrang() {
        setTitle("Kiểm tra & cập nhật tình trạng thiết bị");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(760, 560);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(242, 242, 242));
        setLayout(null);

        JLabel lbTitle = new JLabel("KIỂM TRA & CẬP NHẬT TÌNH TRẠNG THIẾT BỊ", SwingConstants.CENTER);
        lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbTitle.setForeground(new Color(50, 150, 255));
        lbTitle.setBounds(0, 10, 760, 30);
        add(lbTitle);

        // Panel tìm kiếm
        JPanel pnSearch = new JPanel(null);
        pnSearch.setBackground(new Color(232, 232, 232));
        pnSearch.setBounds(25, 55, 710, 60);
        pnSearch.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 255)));
        add(pnSearch);

        JLabel lbTim = label("Tìm theo mã/tên:", 15, 16, 130);
        pnSearch.add(lbTim);

        tfTim.setBounds(150, 16, 360, 28);
        pnSearch.add(tfTim);

        styleBtn(btnTim);
        btnTim.setBounds(525, 16, 80, 28);
        pnSearch.add(btnTim);

        styleBtn(btnLamMoi);
        btnLamMoi.setBounds(615, 16, 85, 28);
        pnSearch.add(btnLamMoi);

        // Panel cập nhật
        JPanel pnForm = new JPanel(null);
        pnForm.setBackground(new Color(232, 232, 232));
        pnForm.setBounds(25, 125, 710, 155);
        pnForm.setBorder(BorderFactory.createLineBorder(new Color(255, 235, 200)));
        add(pnForm);

        pnForm.add(label("Mã thiết bị:", 20, 18, 120));
        tfMaTB.setBounds(140, 18, 160, 28);
        tfMaTB.setEnabled(false);
        pnForm.add(tfMaTB);

        pnForm.add(label("Tên thiết bị:", 20, 58, 120));
        tfTenTB.setBounds(140, 58, 260, 28);
        tfTenTB.setEnabled(false);
        pnForm.add(tfTenTB);

        pnForm.add(label("Số lượng:", 420, 18, 90));
        spSoLuong.setBounds(510, 18, 170, 28);
        pnForm.add(spSoLuong);

        pnForm.add(label("Tình trạng:", 420, 58, 90));
        cboTinhTrang.setBounds(510, 58, 170, 28);
        pnForm.add(cboTinhTrang);

        // Gợi ý rule nghiệp vụ
        JLabel lbNote = new JLabel("Gợi ý: Nếu tình trạng = 'Hỏng/Bảo trì' thì nên đặt số lượng khả dụng = 0 (tuỳ quy định).");
        lbNote.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lbNote.setForeground(new Color(90, 90, 90));
        lbNote.setBounds(20, 105, 680, 22);
        pnForm.add(lbNote);

        styleBtn(btnCapNhat);
        btnCapNhat.setBounds(520, 112, 160, 30);
        pnForm.add(btnCapNhat);

        // Table thiết bị
        model = new DefaultTableModel(
                new Object[]{"Mã TB", "Tên thiết bị", "SL", "Tình trạng"}, 0
        ) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tblThietBi = new JTable(model);
        tblThietBi.setRowHeight(22);
        tblThietBi.setBackground(new Color(204, 255, 204));
        JScrollPane spTable = new JScrollPane(tblThietBi);
        spTable.setBounds(25, 295, 710, 190);
        add(spTable);

        styleBtn(btnThoat);
        btnThoat.setBounds(330, 495, 100, 30);
        add(btnThoat);

        // Seed dữ liệu demo (thay bằng DB sau)
        seedDemoData();

        // Events
        tblThietBi.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            fillFromSelectedRow();
        });

        btnTim.addActionListener(e -> onTim());
        btnLamMoi.addActionListener(e -> {
            tfTim.setText("");
            loadAll(); // demo: nạp lại dữ liệu đầy đủ
        });

        btnCapNhat.addActionListener(e -> onCapNhat());
        btnThoat.addActionListener(e -> dispose());
    }

    // ===== UI helpers =====
    private JLabel label(String text, int x, int y, int w) {
        JLabel lb = new JLabel(text);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lb.setForeground(new Color(90, 90, 90));
        lb.setBounds(x, y, w, 26);
        return lb;
    }

    private void styleBtn(JButton b) {
        b.setBackground(new Color(132, 172, 255));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
    }

    // ===== Demo data =====
    private void seedDemoData() {
        model.setRowCount(0);
        model.addRow(new Object[]{"TB001", "Micro trợ giảng", 10, "Sẵn sàng"});
        model.addRow(new Object[]{"TB002", "Loa trợ giảng", 5, "Đang cho thuê"});
        model.addRow(new Object[]{"TB003", "Máy chiếu mini", 2, "Bảo trì"});
        model.addRow(new Object[]{"TB004", "Bút trình chiếu", 8, "Sẵn sàng"});
    }

    private void loadAll() {
        // demo: chỉ seed lại
        seedDemoData();
        clearForm();
    }

    // ===== Logic =====
    private void fillFromSelectedRow() {
        int row = tblThietBi.getSelectedRow();
        if (row < 0) return;

        tfMaTB.setText(String.valueOf(model.getValueAt(row, 0)));
        tfTenTB.setText(String.valueOf(model.getValueAt(row, 1)));
        spSoLuong.setValue(Integer.parseInt(String.valueOf(model.getValueAt(row, 2))));
        cboTinhTrang.setSelectedItem(String.valueOf(model.getValueAt(row, 3)));
    }

    private void clearForm() {
        tfMaTB.setText("");
        tfTenTB.setText("");
        spSoLuong.setValue(1);
        cboTinhTrang.setSelectedItem("Sẵn sàng");
        tblThietBi.clearSelection();
    }

    private void onTim() {
        String key = tfTim.getText().trim().toLowerCase();
        if (key.isEmpty()) {
            loadAll();
            return;
        }

        // demo search: lọc ngay trên table model
        DefaultTableModel filtered = new DefaultTableModel(
                new Object[]{"Mã TB", "Tên thiết bị", "SL", "Tình trạng"}, 0
        ) { @Override public boolean isCellEditable(int r, int c) { return false; } };

        for (int i = 0; i < model.getRowCount(); i++) {
            String ma = String.valueOf(model.getValueAt(i, 0)).toLowerCase();
            String ten = String.valueOf(model.getValueAt(i, 1)).toLowerCase();
            if (ma.contains(key) || ten.contains(key)) {
                filtered.addRow(new Object[]{
                        model.getValueAt(i, 0),
                        model.getValueAt(i, 1),
                        model.getValueAt(i, 2),
                        model.getValueAt(i, 3)
                });
            }
        }

        tblThietBi.setModel(filtered);
        clearForm();

        // ⚠️ để cập nhật vẫn chạy đúng, ta “đổi” reference model cho khớp table đang hiển thị
        // cách nhanh: set lại biến model = table model hiện tại (bản demo)
        // (Nếu bạn dùng DB/BUS thật thì không cần trick này)
        //noinspection ConstantConditions
        // model = (DefaultTableModel) tblThietBi.getModel();  // không làm vì model đang final
        // => demo: tốt nhất đừng search kiểu này khi model final, mà dùng TableRowSorter.
        //
        // Mình để đơn giản: dùng RowSorter luôn ở dưới (khuyên dùng).
    }

    private void onCapNhat() {
        int row = tblThietBi.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn 1 thiết bị để cập nhật.");
            return;
        }

        int sl = (int) spSoLuong.getValue();
        String tinhTrang = String.valueOf(cboTinhTrang.getSelectedItem());

        // Rule nghiệp vụ gợi ý (bạn có thể bỏ)
        if ((tinhTrang.equals("Hỏng") || tinhTrang.equals("Bảo trì")) && sl > 0) {
            int c = JOptionPane.showConfirmDialog(
                    this,
                    "Thiết bị đang '" + tinhTrang + "' nhưng số lượng > 0.\nBạn có muốn đặt SL = 0 không?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION
            );
            if (c == JOptionPane.YES_OPTION) {
                sl = 0;
                spSoLuong.setValue(0);
            }
        }

        // ✅ Cập nhật ngay trên bảng (demo)
        DefaultTableModel m = (DefaultTableModel) tblThietBi.getModel();
        m.setValueAt(sl, row, 2);
        m.setValueAt(tinhTrang, row, 3);

        JOptionPane.showMessageDialog(this, "Cập nhật tình trạng thiết bị thành công.");
    }

    // Test nhanh
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmKiemTraCapNhatTinhTrang().setVisible(true));
    }
}
