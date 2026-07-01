package com.xixin.health.dto;

import lombok.Data;

@Data
public class SetmealDetailRow {
    private Integer smId;
    private String smName;
    private Integer smType;
    private Integer price;
    private Integer ciId;
    private String ciName;
    private String ciContent;
    private String meaning;
    private String ciRemarks;
    private Integer cdId;
    private String detailName;
    private String unit;
    private Double minrange;
    private Double maxrange;
    private String normalValue;
    private String normalValueString;
    private Integer detailType;
    private String detailRemarks;
}
