package com.xixin.health.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReportDetailUpdateRequest {
    @NotNull(message = "明细报告编号不能为空")
    private Integer cidrId;
    private String value;
    private Integer isError;
}
