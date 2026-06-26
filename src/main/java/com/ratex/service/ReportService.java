package com.ratex.service;

import com.ratex.dto.request.ReportRequest;
import com.ratex.dto.response.ReportResponse;

import java.util.List;

public interface ReportService {

    ReportResponse generateReport(ReportRequest request);

    ReportResponse getReportById(Long reportId);

    List<ReportResponse> getAllReports();

    void deleteReport(Long reportId);

}