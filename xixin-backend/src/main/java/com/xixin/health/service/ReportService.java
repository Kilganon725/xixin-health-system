package com.xixin.health.service;

import com.xixin.health.dto.ReportBatchUpdateRequest;
import com.xixin.health.dto.ReportCompleteRequest;
import com.xixin.health.dto.ReportResponse;

import java.util.List;

public interface ReportService {
    ReportResponse initialize(Integer orderId);

    ReportResponse getReport(Integer orderId);

    ReportResponse updateDetails(Integer orderId, ReportBatchUpdateRequest request);

    ReportResponse complete(Integer orderId, ReportCompleteRequest request);

    List<ReportResponse> listArchivedByUser(String userId);
}
