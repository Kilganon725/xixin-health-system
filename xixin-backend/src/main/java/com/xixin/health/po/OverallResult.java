package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OverallResult {
    private Integer orId;
    private String title;
    private String content;
    private Integer orderId;
}
