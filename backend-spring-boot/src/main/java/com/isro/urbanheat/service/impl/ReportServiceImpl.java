package com.isro.urbanheat.service.impl;

import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.entity.Report;
import com.isro.urbanheat.entity.User;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.repository.ReportRepository;
import com.isro.urbanheat.repository.UserRepository;
import com.isro.urbanheat.service.ReportService;
import com.isro.urbanheat.util.FileStorageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;
    private final CityRepository cityRepository;
    private final UserRepository userRepository;
    private final FileStorageUtil fileStorageUtil;

    @Override
    public List<Report> getReportsForCity(Long cityId) {
        return reportRepository.findByCityIdOrderByCreatedAtDesc(cityId);
    }

    @Override
    public Report generateReport(Long cityId, Long userId, String reportType) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + cityId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        // NOTE: actual PDF/report file bytes are produced by the Python AI service
        // (e.g. via routes_shap/routes_lst) and passed here as an input stream in a
        // fuller implementation. This method wires the DB record + storage path.
        String timestamp = java.time.LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String objectPath = "reports/" + city.getId() + "/" + reportType + "_" + timestamp + ".pdf";

        Report report = Report.builder()
                .city(city)
                .generatedBy(user)
                .title(city.getName() + " - " + reportType + " Report")
                .minioObjectPath(objectPath)
                .reportType(reportType)
                .build();

        return reportRepository.save(report);
    }

    @Override
    public String getDownloadUrl(Long reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found with id: " + reportId));
        return fileStorageUtil.getPresignedUrl(report.getMinioObjectPath());
    }
}
