package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CiDetailedReport {
    private Integer cidrId;
    private String name;
    private String unit;
    private Double minrange;
    private Double maxrange;
    private String normalValue;
    private String normalValueString;
    private Integer type;
    private String value;
    private Integer isError;
    private Integer ciId;
    private Integer orderId;
}
