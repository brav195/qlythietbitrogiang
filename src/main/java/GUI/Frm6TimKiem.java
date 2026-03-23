/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Model.SanPham;
import Process.TimKiemBUS;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Trinh
 */
public final class Frm6TimKiem extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Frm6TimKiem.class.getName());

    DefaultTableModel model = new DefaultTableModel();
    TimKiemBUS tkbus = new TimKiemBUS();
    
    public Frm6TimKiem() {
        initComponents();
        setTitle("Tìm kiếm sản phẩm");
        setLocationRelativeTo(null);
        
        model = (DefaultTableModel) tbTimSP.getModel();
        
        setKhoaField(true);
    }
    
    
    void setKhoaField(boolean e) {
        tfGiaTu.setEnabled(!e);
        tfGiaDen.setEnabled(!e);
        tfTenSP.setEnabled(e);
    }
    
    void setNull() {
        tfGiaTu.setText(null);
        tfGiaDen.setText(null);
        tfTenSP.setText(null);
    }
    
    void ShowData(String tenLoai) {
        model.setRowCount(0);
        try {
            List<SanPham> list = tkbus.getTKByTen(tenLoai);
            for (var s : list) {
                model.addRow(new Object[] {
                    String.format("SP%03d", s.getMa()),
                    s.getTen(),
                    s.getDonGia(),
                    s.getSoLuong()
                });
            }
        }
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi lấy dữ liệu " + e.getMessage());
        }
    }
    
    void ShowData(int giaTu, int giaDen) {
        model.setRowCount(0);
        try {
            List<SanPham> list = tkbus.getTKByGia(giaTu, giaDen);
            for (var s : list) {
                model.addRow(new Object[] {
                    String.format("SP%03d", s.getMa()),
                    s.getTen(),
                    s.getDonGia(),
                    s.getSoLuong()
                });
            }
        }
        catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi lấy dữ liệu " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnTimKiem = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        tfGiaTu = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        tfGiaDen = new javax.swing.JTextField();
        tfTenSP = new javax.swing.JTextField();
        rbTen = new javax.swing.JRadioButton();
        rbGia = new javax.swing.JRadioButton();
        btnThoat = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbTimSP = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(50, 150, 255));
        jLabel1.setText("TÌM KIẾM SẢN PHẨM");

        jPanel1.setBackground(new java.awt.Color(232, 232, 232));
        jPanel1.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(204, 255, 255), new java.awt.Color(255, 204, 204)), javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(204, 204, 255))), new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 204), new java.awt.Color(204, 255, 255), new java.awt.Color(204, 255, 204), new java.awt.Color(255, 204, 204))));

        btnTimKiem.setBackground(new java.awt.Color(132, 172, 255));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(255, 255, 255));
        btnTimKiem.setText("TÌM KIẾM");
        btnTimKiem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Tên sản phẩm:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Giá từ:");

        tfGiaTu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tfGiaTu.setEnabled(false);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Giá đến:");

        tfGiaDen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tfGiaDen.setEnabled(false);

        tfTenSP.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        buttonGroup1.add(rbTen);
        rbTen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbTen.setForeground(new java.awt.Color(102, 102, 102));
        rbTen.setSelected(true);
        rbTen.setText("Theo Tên");
        rbTen.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rbTen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbTenActionPerformed(evt);
            }
        });

        buttonGroup1.add(rbGia);
        rbGia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbGia.setForeground(new java.awt.Color(102, 102, 102));
        rbGia.setText("Theo Giá");
        rbGia.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rbGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbGiaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(78, 78, 78)
                                .addComponent(btnTimKiem))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tfTenSP, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfGiaTu, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tfGiaDen, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbTen)
                    .addComponent(rbGia))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(tfTenSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(rbTen)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(tfGiaTu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(tfGiaDen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbGia))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(btnTimKiem)
                .addContainerGap())
        );

        btnThoat.setBackground(new java.awt.Color(132, 172, 255));
        btnThoat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThoat.setForeground(new java.awt.Color(255, 255, 255));
        btnThoat.setText("Thoát");
        btnThoat.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnThoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThoatActionPerformed(evt);
            }
        });

        tbTimSP.setBackground(new java.awt.Color(204, 255, 204));
        tbTimSP.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tbTimSP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã SP", "Tên sản phẩm", "Giá bán", "Số lượng"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tbTimSP);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(161, 161, 161)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(212, 212, 212)
                        .addComponent(btnThoat)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(btnThoat)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThoatActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnThoatActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        // TODO add your handling code here:
        String ten = tfTenSP.getText();
        String giatu = tfGiaTu.getText();
        String giaden = tfGiaDen.getText();
        
        if (rbTen.isSelected()) {
            if (ten.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập tên sản phẩm!");
                tfTenSP.requestFocus();
                return;
            }
            ShowData(ten);
            
        } else if (rbGia.isSelected()) {
            if (giatu.isEmpty() || giaden.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập khoảng giá!");
                tfGiaTu.requestFocus();
                return;
            }
            try {
                int gtu = Integer.parseInt(giatu);
                int gden = Integer.parseInt(giaden);
                if (gtu < 0) {
                    JOptionPane.showMessageDialog(null, "Giá không được âm!");
                    return;
                }
                if (gtu > gden) {
                    JOptionPane.showMessageDialog(null, "Giá từ phái <= Giá đến!");
                    return;
                }
                ShowData(gtu, gden);
                
            } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Giá phải là số nguyên hợp lệ.");
            tfGiaTu.requestFocus();
            return;
            }
        }
        if (model.getRowCount() == 0) {
            if (rbTen.isSelected()) {
                JOptionPane.showMessageDialog(null, "Không tìm thấy sản phẩm có tên \"" + ten + "\".");
            } else if (rbGia.isSelected()) {
                JOptionPane.showMessageDialog(null, "Không tìm thấy sản phẩm có giá từ " + giatu + " đến " + giaden + ".");
            }
        }
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void rbTenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbTenActionPerformed
        // TODO add your handling code here:
        setKhoaField(true);
        setNull();
        tfTenSP.requestFocus();
    }//GEN-LAST:event_rbTenActionPerformed

    private void rbGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbGiaActionPerformed
        // TODO add your handling code here:
        setKhoaField(false);
        setNull();
        tfGiaDen.requestFocus();
        tfGiaTu.setText("0");
    }//GEN-LAST:event_rbGiaActionPerformed


//    public static void main(String args[]) {
//        java.awt.EventQueue.invokeLater(() -> new Frm6TimKiem().setVisible(true));
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnThoat;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rbGia;
    private javax.swing.JRadioButton rbTen;
    private javax.swing.JTable tbTimSP;
    private javax.swing.JTextField tfGiaDen;
    private javax.swing.JTextField tfGiaTu;
    private javax.swing.JTextField tfTenSP;
    // End of variables declaration//GEN-END:variables
}
