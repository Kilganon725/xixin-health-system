package com.xixin.health.dto;

import com.xixin.health.po.OverallResult;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {
    private OrderDetailResponse orderDetail;
    private List<ReportItemResponse> items;
    private List<OverallResult> overallResults;
}
