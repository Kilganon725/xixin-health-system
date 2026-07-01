package com.xixin.health.dto;

import com.xixin.health.po.CiDetailedReport;
import com.xixin.health.po.CiReport;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportItemResponse {
    private CiReport report;
    private List<CiDetailedReport> details;
}
