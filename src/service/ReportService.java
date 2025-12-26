package service;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import model.Barang;

import java.util.*;

public class ReportService {

    public void generateLaporanBarang(List<Barang> data) {
        try {
            // 1. Load .jrxml
            String path = "report/laporan.jrxml";
            JasperReport report = JasperCompileManager.compileReport(path);

            // 2. Masukkan data
            JRBeanCollectionDataSource dataSource =
                new JRBeanCollectionDataSource(data);

            // 3. Parameter laporan
            Map<String, Object> params = new HashMap<>();
            params.put("judul", "Laporan Data Barang Gudang");

            // 4. Fill report
            JasperPrint print = JasperFillManager.fillReport(report, params, dataSource);

            // 5. Export PDF
            JasperExportManager.exportReportToPdfFile(print, "LaporanBarang.pdf");

            System.out.println("✔ LaporanBarang.pdf berhasil dibuat.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}