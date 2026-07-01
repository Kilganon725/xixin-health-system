package com.xixin.health.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OverallResultRequest {
    @NotBlank(message = "总检标题不能为空")
    private String title;
    private String content;
}
