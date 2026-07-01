package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckItemDetail {
    private Integer cdId;
    private String name;
    private String unit;
    private Double minrange;
    private Double maxrange;
    private String normalValue;
    private String normalValueString;
    private Integer type;
    private Integer ciId;
    private String remarks;
}
