package com.isro.urbanheat.service;

import com.isro.urbanheat.entity.Report;

import java.util.List;

public interface ReportService {

    List<Report> getReportsForCity(Long cityId);

    Report generateReport(Long cityId, Long userId, String reportType);

    String getDownloadUrl(Long reportId);
}