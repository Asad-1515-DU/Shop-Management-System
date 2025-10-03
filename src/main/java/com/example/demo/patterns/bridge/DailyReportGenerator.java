package com.example.demo.patterns.bridge;

import com.example.demo.models.SaleReportRow;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;

public class DailyReportGenerator extends ReportGenerator {
    public DailyReportGenerator(ReportExporter exporter) {
        super(exporter);
    }
    @Override
    public void generateReport(List<SaleReportRow> data, String filePath) {
        LocalDate today = LocalDate.now();
        List<SaleReportRow> filtered = data.stream()
            .filter(row -> today.equals(row.getDate()))
            .collect(Collectors.toList());
        exporter.export(filtered, filePath);
    }
}

