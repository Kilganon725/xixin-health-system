package com.xixin.health.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalendarResponse {
    private String ymd;
    private Integer total;
    private Integer existing;
    private Integer remainder;
    private Boolean bookable;
}
