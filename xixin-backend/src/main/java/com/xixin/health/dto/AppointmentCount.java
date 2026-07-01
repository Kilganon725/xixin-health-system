package com.xixin.health.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AppointmentCount {
    private LocalDate orderDate;
    private Integer existing;
}
