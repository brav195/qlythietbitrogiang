/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Model.CTHoaDon;
import Model.SanPham;

import Process.CTHoaDonBUS;
import Process.SanPhamBUS;
import Process.xuatHoaDonPDF;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingWorker;

import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Trinh
 */
public final class Frm5CTHoaDon extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Frm5CTHoaDon.class.getName());
    
    CTHoaDonBUS cthdbus = new CTHoaDonBUS();
    SanPhamBUS spbus = new SanPhamBUS();
    
    Frm3SanPham fsp;
    Frm4HoaDon fhd;
    List<SanPham> sanPhamList;
    
    DefaultTableModel model = new DefaultTableModel();
    
    private int maHD_current;
    private boolean them = true;
    private int OldQty = 0; // lưu số lượng cũ khi sửa
    
    
    
    public Frm5CTHoaDon() {
        initComponents();
        setLocationRelativeTo(null);
        
        model = (DefaultTableModel) tblCTHoaDon.getModel();
        SpinnerNumberModel modelSL = new SpinnerNumberModel(1, 1, 999, 1);
        spiSL.setModel(modelSL);
        
        
        tfMaHD.setEnabled(false);
        tfThanhTien.setEnabled(false);
        
        loadSanPham();
        setFieldsEnabled(false);
        setButton(true);
    }
    
    public void setLienKetHD(int id, Frm4HoaDon fhd, Frm3SanPham fsp) {
         maHD_current = id;
         this.fhd = fhd;
         this.fsp = fsp;
         
         setTitle("Chi tiết " + String.format("HD%03d", maHD_current));
         tfMaHD.setText(String.valueOf(maHD_current));
         ShowData();
    }
    

    void ShowData() {
        new SwingWorker<List<CTHoaDon>, Void>() {
            @Override
            protected List<CTHoaDon> doInBackground() throws Exception {
                // Tác vụ chậm: Gọi CSDL
                return cthdbus.getCTHDByMa(maHD_current);
            }

            @Override
            protected void done() {
                try {
                    // Tác vụ nhanh: Cập nhật UI
                    List<CTHoaDon> list = get();
                    model.setRowCount(0);
                    for (var ct : list) {
                        model.addRow(new Object[] {
                            String.format("HD%03d", maHD_current), 
                            String.format("SP%03d", ct.getMaSP()), 
                            ct.getSoLuong(),
                            ct.getDonGia(),
                            ct.getThanhTien()
                        });
                    }
                } catch (Exception e) {
                    logger.log(java.util.logging.Level.SEVERE, "Lỗi tải chi tiết HD", e);
                    JOptionPane.showMessageDialog(Frm5CTHoaDon.this, "Lỗi tải dữ liệu chi tiết HĐ! " + e.getMessage());
                }
            }
        }.execute();
    }
    
    private void loadSanPham() {
        new SwingWorker<List<SanPham>, Void>() {
            @Override
            protected List<SanPham> doInBackground() throws Exception {
                return spbus.getListSanPham();
            }
            @Override
            protected void done() {
                try {
                    sanPhamList = get();
                    cbSP.removeAllItems();
                    for (SanPham s : sanPhamList) {
                        cbSP.addItem(s.getMa() + " - " + s.getTen());
                    }
                } catch (Exception e) {
                    logger.log(java.util.logging.Level.SEVERE, "Lỗi tải sản phẩm", e);
                    JOptionPane.showMessageDialog(Frm5CTHoaDon.this, "Lỗi tải sản phẩm!" + e.getMessage());
                }
            }   
        }.execute();
    }
    
    public String getTenFromList(int id) {
        if (sanPhamList != null) {
            for (var s : sanPhamList) {
                if (s.getMa() == id) return s.getTen();
            }
        }
        return "";
    }

    
    private void setFieldsEnabled(boolean e) {
        cbSP.setEnabled(e);
        spiSL.setEnabled(e);
        tfDonGia.setEnabled(e);
    }
    
    void setButton(boolean e) {
        btnThem.setEnabled(e);
        btnSua.setEnabled(!e);
        btnXoa.setEnabled(!e);
        btnLuu.setEnabled(!e);
        btnHuy.setEnabled(!e);
    }
    
    void setNull() {
        tfDonGia.setText("0");
        tfThanhTien.setText("0");
    }

    private void calcThanhTien() {
        try {
//            int sl = Integer.parseInt(spiSL.getValue().toString());
            int sl = (int) spiSL.getValue();
            double dg = Double.parseDouble(tfDonGia.getText().trim());
            double tt = sl * dg;
            tfThanhTien.setText(String.valueOf(tt));
        } catch (Exception ex) {
            tfThanhTien.setText("0");
        }
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblCTHoaDon = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLuu = new javax.swing.JButton();
        btnHuy = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        tfMaHD = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        tfDonGia = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btnInHoaDon = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        tfThanhTien = new javax.swing.JTextField();
        cbSP = new javax.swing.JComboBox<>();
        spiSL = new javax.swing.JSpinner();
        jLabel7 = new javax.swing.JLabel();
        btnThoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblCTHoaDon.setBackground(new java.awt.Color(204, 255, 204));
        tblCTHoaDon.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblCTHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã HD", "Mã SP", "Số lượng", "Đơn giá", "Thành tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCTHoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCTHoaDonMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCTHoaDon);

        jPanel1.setBackground(new java.awt.Color(232, 232, 232));
        jPanel1.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 204, 255)), new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 204), new java.awt.Color(255, 204, 204), new java.awt.Color(204, 255, 204), new java.awt.Color(204, 204, 255))));

        btnThem.setBackground(new java.awt.Color(132, 172, 255));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm SP");
        btnThem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setBackground(new java.awt.Color(132, 172, 255));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Sửa");
        btnSua.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setBackground(new java.awt.Color(132, 172, 255));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xoá SP");
        btnXoa.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnLuu.setBackground(new java.awt.Color(132, 172, 255));
        btnLuu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLuu.setForeground(new java.awt.Color(255, 255, 255));
        btnLuu.setText("Lưu");
        btnLuu.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

        btnHuy.setBackground(new java.awt.Color(132, 172, 255));
        btnHuy.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHuy.setForeground(new java.awt.Color(255, 255, 255));
        btnHuy.setText("Huỷ");
        btnHuy.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnHuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(btnThem)
                .addGap(29, 29, 29)
                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnXoa)
                .addGap(28, 28, 28)
                .addComponent(btnLuu, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnHuy, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnXoa)
                    .addComponent(btnLuu)
                    .addComponent(btnHuy)
                    .addComponent(btnSua))
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(232, 232, 232));
        jPanel2.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(204, 204, 255), new java.awt.Color(204, 255, 255), new java.awt.Color(255, 204, 204), new java.awt.Color(204, 255, 204)), javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 204, 204))));

        tfMaHD.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Mã HĐ:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Đơn giá:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Số lượng:");

        tfDonGia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(225, 55, 55));
        jLabel5.setText("Thành tiền:");

        btnInHoaDon.setBackground(new java.awt.Color(132, 172, 255));
        btnInHoaDon.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInHoaDon.setForeground(new java.awt.Color(255, 255, 255));
        btnInHoaDon.setText("In hoá đơn");
        btnInHoaDon.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnInHoaDon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInHoaDonActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Sản phẩm:");

        tfThanhTien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tfThanhTien.setEnabled(false);

        cbSP.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbSP.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbSPActionPerformed(evt);
            }
        });

        spiSL.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spiSL.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spiSLStateChanged(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfMaHD, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbSP, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(jLabel2))
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(tfDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(jLabel5))
                            .addComponent(spiSL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tfThanhTien, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(21, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnInHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(tfMaHD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnInHoaDon)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(spiSL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(tfDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(tfThanhTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(50, 150, 255));
        jLabel7.setText("CHI TIẾT HOÁ ĐƠN");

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(191, 191, 191)
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1))
                        .addGap(10, 10, 10)
                        .addComponent(jLabel6))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(257, 257, 257)
                        .addComponent(btnThoat)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnThoat)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbSPActionPerformed
        // TODO add your handling code here:
        try {
            String selected = cbSP.getSelectedItem().toString();
            int maSP = Integer.parseInt(selected.split(" - ")[0]);
            double dongia = cthdbus.getDonGia(maSP);

            tfDonGia.setText(String.valueOf(dongia));
            calcThanhTien();
        }
        catch (Exception ex) {
            setNull();
        }
    }//GEN-LAST:event_cbSPActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        // TODO add your handling code here:
        int row = tblCTHoaDon.getSelectedRow();
        if (row != -1) {
            int mahd = Integer.parseInt(tblCTHoaDon.getValueAt(row, 0).toString().replaceAll("[^0-9]", ""));
            int masp = Integer.parseInt(tblCTHoaDon.getValueAt(row, 1).toString().replaceAll("[^0-9]", ""));
            String tensp = getTenFromList(masp);

            if (JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn xoá sản phẩm " + tensp + " ?", "Thông báo", 2) == 0) {
                String kq = cthdbus.xoaSPHD(mahd, masp);
                
                if (kq.contains("thành công")) {
                    JOptionPane.showMessageDialog(this, kq, "Thông báo", 1);
                    ShowData();
                    if (fhd != null && fsp != null) {
                        fhd.ShowData();
                        fsp.ShowData();
                    }
                }
                else {
                    JOptionPane.showMessageDialog(this, kq, "Thông báo", 1);
                }
            }
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        // TODO add your handling code here:
        them = true;
        tblCTHoaDon.clearSelection();
        btnThem.setEnabled(false);
        btnLuu.setEnabled(true);
        btnHuy.setEnabled(true);
        setNull();
        setFieldsEnabled(true);

        setNull();
        cbSP.setSelectedIndex(0);
        spiSL.requestFocus();
    }//GEN-LAST:event_btnThemActionPerformed

    private void tblCTHoaDonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCTHoaDonMouseClicked
        // TODO add your handling code here:
        int row = tblCTHoaDon.getSelectedRow();
        if (row != -1) {
            String mahdText = tblCTHoaDon.getValueAt(row, 0).toString();
//            int mahd = Integer.parseInt(mahdText.replaceAll("[^0-9]", ""));
            int masp = Integer.parseInt(tblCTHoaDon.getValueAt(row, 1).toString().replaceAll("[^0-9]", ""));
            int soluong = Integer.parseInt(tblCTHoaDon.getValueAt(row, 2).toString());
            double dongia = Double.parseDouble(tblCTHoaDon.getValueAt(row, 3).toString());

            String tensp = getTenFromList(masp);

            tfMaHD.setText(mahdText);
            cbSP.setSelectedItem(masp + " - " + tensp);
            spiSL.setValue(soluong);
            tfDonGia.setText(String.valueOf(dongia));

            calcThanhTien();

            btnXoa.setEnabled(true);
            btnSua.setEnabled(true);
            setFieldsEnabled(false);
        }
    }//GEN-LAST:event_tblCTHoaDonMouseClicked

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        // TODO add your handling code here:
        setFieldsEnabled(false);
        setButton(true);
    }//GEN-LAST:event_btnHuyActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        // TODO add your handling code here:
        int row = tblCTHoaDon.getSelectedRow();
        if (row != -1) {
            int maSP = Integer.parseInt(tblCTHoaDon.getValueAt(row,1).toString().replaceAll("[^0-9]",""));
            int soLuong = Integer.parseInt(tblCTHoaDon.getValueAt(row,2).toString());
            double donGia = Double.parseDouble(tblCTHoaDon.getValueAt(row,3).toString());

            tfMaHD.setText(String.valueOf(maHD_current));
            cbSP.setSelectedItem(maSP + " - " + getTenFromList(maSP));
            tfDonGia.setText(String.valueOf(donGia));
            OldQty = soLuong;

            them = false;
            setFieldsEnabled(true);
            setButton(true);
            cbSP.setEnabled(false);
            btnThem.setEnabled(false);
            btnLuu.setEnabled(true);
            btnHuy.setEnabled(true);
        }

        
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        // TODO add your handling code here:
            if (tfDonGia.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            int maHD = maHD_current;
            String selected = cbSP.getSelectedItem().toString();
            int maSP = Integer.parseInt(selected.split(" - ")[0]);
            int soLuong = Integer.parseInt(spiSL.getValue().toString());
            double donGia = Double.parseDouble(tfDonGia.getText().trim());
            
            String kt = cthdbus.KiemTraSL(soLuong, OldQty, maSP, them);
            
            if (kt.contains("OK")) {
                CTHoaDon cthd = new CTHoaDon(maHD, maSP, soLuong, donGia);
                String kq = cthdbus.xuLySPHD(cthd, OldQty, maHD, them);
                
                if (kq.contains("Thêm") || kq.contains("Cập nhật")) {
                    JOptionPane.showMessageDialog(this, kq, "Thông báo", 1);
                    ShowData();
                    if (fhd != null && fsp != null) {
                        fhd.ShowData();
                        fsp.ShowData();
                    }
                }
                else {
                    JOptionPane.showMessageDialog(this, kq, "Lỗi", 0);
                }
            }
            else {
                JOptionPane.showMessageDialog(this, kt, "Thông báo", 1);
                spiSL.requestFocus();
                return;
            } 
        setButton(true);
        setFieldsEnabled(false);
    }//GEN-LAST:event_btnLuuActionPerformed

    private void btnThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThoatActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnThoatActionPerformed

    private void spiSLStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spiSLStateChanged
        // TODO add your handling code here:
        calcThanhTien();
    }//GEN-LAST:event_spiSLStateChanged

    private void btnInHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInHoaDonActionPerformed
        // TODO add your handling code here:
        xuatHoaDonPDF pdf = new xuatHoaDonPDF();
        try {
            List<CTHoaDon> list = cthdbus.getCTHDByMa(maHD_current);
            double tongtien = cthdbus.getTongTien(maHD_current);
            String maText = String.format("HD%03d", maHD_current);

            pdf.xuatHoaDonPDF(maText, list, tongtien);
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Có lỗi xảy ra trong quá trình xuất PDF: " + e.getMessage(), "Lỗi Hệ thống", 0);
        }
    }//GEN-LAST:event_btnInHoaDonActionPerformed

    
//    public static void main(String args[]) {
//        java.awt.EventQueue.invokeLater(() -> new Frm5CTHoaDon().setVisible(true));
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnInHoaDon;
    private javax.swing.JButton btnLuu;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnThoat;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cbSP;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner spiSL;
    private javax.swing.JTable tblCTHoaDon;
    private javax.swing.JTextField tfDonGia;
    private javax.swing.JTextField tfMaHD;
    private javax.swing.JTextField tfThanhTien;
    // End of variables declaration//GEN-END:variables
}