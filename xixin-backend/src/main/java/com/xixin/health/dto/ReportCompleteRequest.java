package com.xixin.health.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ReportCompleteRequest {
    @Valid
    @NotEmpty(message = "总检结论不能为空")
    private List<OverallResultRequest> overallResults;
}
