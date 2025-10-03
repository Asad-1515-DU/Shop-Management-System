package com.example.demo.patterns.bridge;

import com.example.demo.models.SaleReportRow;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.util.List;

public class PdfReportExporter implements ReportExporter {
    @Override
    public void export(List<SaleReportRow> data, String filePath) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();
            document.add(new Paragraph("Sales Report"));
            PdfPTable table = new PdfPTable(4);
            table.addCell("Product");
            table.addCell("Quantity");
            table.addCell("Profit");
            table.addCell("Date");
            for (SaleReportRow row : data) {
                table.addCell(row.getProduct());
                table.addCell(String.valueOf(row.getQuantity()));
                table.addCell(String.format("%.2f", row.getProfit()));
                table.addCell(row.getDate() != null ? row.getDate().toString() : "");
            }
            document.add(table);
        } catch (Exception e) {
            throw new RuntimeException("Failed to export PDF: " + e.getMessage(), e);
        } finally {
            document.close();
        }
    }
}
