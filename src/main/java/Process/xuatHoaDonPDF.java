/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import Model.CTHoaDon;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
//import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Trinh
 */
public class xuatHoaDonPDF {
    public void xuatHoaDonPDF(String maHoaDon, List<CTHoaDon> dsChiTiet, double tongTien) {
        String fileName = "HoaDon_" + maHoaDon + ".pdf";
        String filePath = "D:/Reports/" + fileName;

        // 1. Cấu hình Font Tiếng Việt
        PdfFont vietnameseFont;
        try {
            // Sử dụng font có sẵn trong máy tính
            String FONT_PATH = "c:/windows/fonts/arial.ttf"; 
            if (!new File(FONT_PATH).exists()) {
                 // Nếu không tìm thấy, báo lỗi hoặc dùng font mặc định không dấu
                 JOptionPane.showMessageDialog(null, "Không tìm thấy Font Arial.ttf. Xuất PDF không dấu.", "Lỗi Font", 0);
                 vietnameseFont = PdfFontFactory.createFont(); // Dùng font mặc định
            } else {
                 vietnameseFont = PdfFontFactory.createFont(FONT_PATH, "Identity-H", PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        try {
            // 2. Khởi tạo Writer và Document
            PdfWriter writer = new PdfWriter(filePath);
            PdfDocument pdf = new PdfDocument(writer);

            try (Document document = new Document(pdf)) {
                // --- 3. Thêm Tiêu đề và Thông tin chung ---
                Paragraph title = new Paragraph("HOÁ ĐƠN THANH TOÁN")
                        .setFont(vietnameseFont)
                        .setFontSize(18)
                        .setBold()
                        .setTextAlignment(TextAlignment.CENTER);
                document.add(title);
                
                Paragraph maHD = new Paragraph("Mã Hóa Đơn: " + maHoaDon)
                        .setFont(vietnameseFont)
                        .setFontSize(12);
                document.add(maHD);
                document.add(new Paragraph("\n")); // Xuống dòng
                
                // --- 4. Tạo Bảng Chi tiết Sản phẩm ---
                // Tạo bảng 4 cột
                float[] columnWidths = {1f, 1f, 4f, 4f};
                Table table = new Table(columnWidths).setWidth(UnitValue.createPercentValue(100));
                // Thêm tiêu đề cột
                table.addHeaderCell(new Cell().add(new Paragraph("Mã Sản Phẩm").setFont(vietnameseFont).setBold()));
                table.addHeaderCell(new Cell().add(new Paragraph("Số Lượng").setFont(vietnameseFont).setBold()));
                table.addHeaderCell(new Cell().add(new Paragraph("Đơn Giá").setFont(vietnameseFont).setBold()));
                table.addHeaderCell(new Cell().add(new Paragraph("Thành Tiền").setFont(vietnameseFont).setBold()));
                
                // --- 5. Đổ dữ liệu vào bảng ---
                for (CTHoaDon ct : dsChiTiet) {
                    
                    table.addCell(new Cell().add(new Paragraph(String.valueOf(ct.getMaSP())).setFont(vietnameseFont)));
                    table.addCell(new Cell().add(new Paragraph(String.valueOf(ct.getSoLuong())).setFont(vietnameseFont)));
                    
                    // Định dạng số tiền
                    String donGiaFormatted = String.format("%,.0f", ct.getDonGia());
                    table.addCell(new Cell().add(new Paragraph(donGiaFormatted).setFont(vietnameseFont)));
                    
                    String thanhTienFormatted = String.format("%,.0f", ct.getThanhTien());
                    table.addCell(new Cell().add(new Paragraph(thanhTienFormatted).setFont(vietnameseFont)));
                }   
                document.add(table);
                
                // --- 6. Thêm Tổng cộng ---
                document.add(new Paragraph("\n"));
                Paragraph total = new Paragraph("TỔNG TIỀN THANH TOÁN: " + String.format("%,.0f", tongTien) + " VNĐ")
                        .setFont(vietnameseFont)
                        .setFontSize(14)
                        .setBold()
                        .setTextAlignment(TextAlignment.RIGHT);
                document.add(total);
                
                // --- 7. Đóng tài liệu và Mở file ---
            }

            JOptionPane.showMessageDialog(null, "Xuất Hóa đơn PDF thành công tại:\n" + filePath);

            // Mở file vừa tạo
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(new File(filePath));
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tạo file PDF: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}