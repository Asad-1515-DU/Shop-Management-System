package com.example.demo.patterns.bridge;

import com.example.demo.models.SaleReportRow;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;

public class MonthlyReportGenerator extends ReportGenerator {
    public MonthlyReportGenerator(ReportExporter exporter) {
        super(exporter);
    }
    @Override
    public void generateReport(List<SaleReportRow> data, String filePath) {
        LocalDate today = LocalDate.now();
        List<SaleReportRow> filtered = data.stream()
            .filter(row -> row.getDate() != null && row.getDate().getMonth() == today.getMonth() && row.getDate().getYear() == today.getYear())
            .collect(Collectors.toList());
        exporter.export(filtered, filePath);
    }
}


