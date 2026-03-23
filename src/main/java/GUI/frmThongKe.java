/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;

/**
 *
 * @author Trinh
 */
public class frmThongKe extends javax.swing.JFrame {
    
    private static final Logger logger = Logger.getLogger(frmThongKe.class.getName());

    private JDateChooser dcFromDate, dcToDate;
    private JComboBox<String> cbFilterType;

    private JLabel lbTongDoanhThu, lbTongChiPhi, lbLoiNhuanGop;
    private JTable tblChiTiet;
    private JPanel chartPanel;

    /**
     * Creates new form frmNhanVien
     */
    public frmThongKe() {
        initComponents();
        initCustomUI();
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Thống kê - Báo cáo (Admin)");
    }
private void initCustomUI() {
        setSize(900, 700);
        setLayout(null);
        getContentPane().setBackground(new Color(242, 242, 242));

        // TITLE
        JLabel lbTitle = new JLabel("THỐNG KÊ & BÁO CÁO");
        lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbTitle.setForeground(new Color(50, 150, 255));
        lbTitle.setBounds(330, 10, 300, 40);
        add(lbTitle);

        // ==============================================
        // BỘ LỌC THỜI GIAN
        // ==============================================
        JLabel lbFrom = new JLabel("Từ ngày:");
        lbFrom.setBounds(40, 70, 80, 25);
        add(lbFrom);

        dcFromDate = new JDateChooser();
        dcFromDate.setDateFormatString("dd/MM/yyyy");
        dcFromDate.setBounds(110, 70, 150, 25);
        add(dcFromDate);

        JLabel lbTo = new JLabel("Đến ngày:");
        lbTo.setBounds(300, 70, 80, 25);
        add(lbTo);

        dcToDate = new JDateChooser();
        dcToDate.setDateFormatString("dd/MM/yyyy");
        dcToDate.setBounds(380, 70, 150, 25);
        add(dcToDate);

        // ==============================================
        // COMBOBOX FILTER
        // ==============================================
        JLabel lbFilter = new JLabel("Theo:");
        lbFilter.setBounds(570, 70, 50, 25);
        add(lbFilter);

        cbFilterType = new JComboBox<>(
                new String[]{"Theo Nhân viên", "Theo Sản phẩm", "Theo Khách hàng"}
        );
        cbFilterType.setBounds(620, 70, 200, 25);
        add(cbFilterType);

        JButton btnLoc = new JButton("Lọc dữ liệu");
        btnLoc.setBounds(750, 105, 110, 30);
        btnLoc.setBackground(new Color(0, 153, 255));
        btnLoc.setForeground(Color.WHITE);
        add(btnLoc);
        btnLoc.addActionListener(e -> loadData());

        // ==============================================
        // CARD TỔNG QUAN
        // ==============================================
        JPanel pnlTongQuan = new JPanel();
        pnlTongQuan.setLayout(null);
        pnlTongQuan.setBounds(30, 150, 830, 120);
        pnlTongQuan.setBackground(Color.WHITE);
        pnlTongQuan.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(pnlTongQuan);

        // DOANH THU
        JLabel lbDT = new JLabel("Tổng Doanh thu");
        lbDT.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbDT.setBounds(40, 10, 150, 20);
        pnlTongQuan.add(lbDT);

        lbTongDoanhThu = new JLabel("0");
        lbTongDoanhThu.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lbTongDoanhThu.setBounds(40, 40, 200, 40);
        pnlTongQuan.add(lbTongDoanhThu);

        // CHI PHÍ
        JLabel lbCP = new JLabel("Tổng Chi phí");
        lbCP.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbCP.setBounds(300, 10, 150, 20);
        pnlTongQuan.add(lbCP);

        lbTongChiPhi = new JLabel("0");
        lbTongChiPhi.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lbTongChiPhi.setBounds(300, 40, 200, 40);
        pnlTongQuan.add(lbTongChiPhi);

        // LỢI NHUẬN
        JLabel lbLN = new JLabel("Lợi nhuận gộp");
        lbLN.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbLN.setBounds(560, 10, 150, 20);
        pnlTongQuan.add(lbLN);

        lbLoiNhuanGop = new JLabel("0");
        lbLoiNhuanGop.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lbLoiNhuanGop.setBounds(560, 40, 200, 40);
        pnlTongQuan.add(lbLoiNhuanGop);

        // ==============================================
        // BẢNG CHI TIẾT
        // ==============================================
        JLabel lbBang = new JLabel("Bảng Chi tiết:");
        lbBang.setBounds(30, 290, 150, 25);
        add(lbBang);

        tblChiTiet = new JTable(new DefaultTableModel(
                new Object[][]{},
                new String[]{"Ngày", "Doanh thu", "Chi phí", "Lợi nhuận gộp"}
        ));
        tblChiTiet.setRowHeight(25);

        JScrollPane sp = new JScrollPane(tblChiTiet);
        sp.setBounds(30, 320, 830, 180);
        add(sp);

        // ==============================================
        // CHART PANEL (placeholder)
        // ==============================================
        JLabel lbChart = new JLabel("Biểu đồ (Chart):");
        lbChart.setBounds(30, 510, 200, 20);
        add(lbChart);

        chartPanel = new JPanel();
        chartPanel.setBounds(30, 540, 830, 100);
        chartPanel.setBackground(new Color(235, 235, 235));
        chartPanel.setBorder(BorderFactory.createDashedBorder(Color.GRAY));
        add(chartPanel);
    }


    private void loadData() {
        try {
            if (dcFromDate.getDate() == null || dcToDate.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày!");
                return;
            }

            java.sql.Date from = new java.sql.Date(dcFromDate.getDate().getTime());
            java.sql.Date to = new java.sql.Date(dcToDate.getDate().getTime());

            // ===== Tổng quan =====
            ResultSet rsTong = DAO.ThongKeDAO.getTongQuan(from, to);
            if (rsTong.next()) {
                lbTongDoanhThu.setText(rsTong.getString("TongDT"));
                lbTongChiPhi.setText(rsTong.getString("TongCP"));
                lbLoiNhuanGop.setText(rsTong.getString("LoiNhuan"));
            }

            // ===== Bảng chi tiết =====
            ResultSet rs = DAO.ThongKeDAO.getThongKe(from, to);

            DefaultTableModel model = (DefaultTableModel) tblChiTiet.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getDate("Ngay"),
                    rs.getInt("DoanhThu"),
                    rs.getInt("ChiPhi"),
                    rs.getInt("LoiNhuan")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage());
            e.printStackTrace();
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 379, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        try {
//            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (Exception ex) {
//            logger.log(Level.SEVERE, null, ex);
//        }
//
//        java.awt.EventQueue.invokeLater(() -> new frmThongKe().setVisible(true));
//    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

