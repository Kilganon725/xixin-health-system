package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.dto.ReportBatchUpdateRequest;
import com.xixin.health.dto.ReportCompleteRequest;
import com.xixin.health.dto.ReportResponse;
import com.xixin.health.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/orders/{orderId}/initialize")
    public ApiResponse<ReportResponse> initialize(@PathVariable Integer orderId) {
        return ApiResponse.success(reportService.initialize(orderId));
    }

    @GetMapping("/orders/{orderId}")
    public ApiResponse<ReportResponse> getReport(@PathVariable Integer orderId) {
        return ApiResponse.success(reportService.getReport(orderId));
    }

    @PutMapping("/orders/{orderId}/details")
    public ApiResponse<ReportResponse> updateDetails(@PathVariable Integer orderId,
                                                     @Valid @RequestBody ReportBatchUpdateRequest request) {
        return ApiResponse.success(reportService.updateDetails(orderId, request));
    }

    @PostMapping("/orders/{orderId}/complete")
    public ApiResponse<ReportResponse> complete(@PathVariable Integer orderId,
                                                @Valid @RequestBody ReportCompleteRequest request) {
        return ApiResponse.success(reportService.complete(orderId, request));
    }

    @GetMapping("/users/{userId}")
    public ApiResponse<List<ReportResponse>> listArchivedByUser(@PathVariable String userId) {
        return ApiResponse.success(reportService.listArchivedByUser(userId));
    }
}
