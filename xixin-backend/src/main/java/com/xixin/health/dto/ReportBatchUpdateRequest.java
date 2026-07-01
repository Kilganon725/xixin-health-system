package com.xixin.health.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ReportBatchUpdateRequest {
    @Valid
    @NotEmpty(message = "检查明细不能为空")
    private List<ReportDetailUpdateRequest> details;
}
