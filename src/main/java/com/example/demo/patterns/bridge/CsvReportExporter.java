package com.example.demo.patterns.bridge;

import com.example.demo.models.SaleReportRow;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.example.demo.models.SaleReportRow;
import com.example.demo.patterns.bridge.ReportExporter;

import java.util.List;

public class CsvReportExporter implements ReportExporter {
    @Override
    public void export(List<SaleReportRow> data, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("Product,Quantity,Profit,Date\n");
            for (SaleReportRow row : data) {
                writer.write(String.format("%s,%d,%.2f,%s\n",
                        row.getProduct(),
                        row.getQuantity(),
                        row.getProfit(),
                        row.getDate() != null ? row.getDate().toString() : ""
                ));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to export CSV: " + e.getMessage(), e);
        }
    }
}

