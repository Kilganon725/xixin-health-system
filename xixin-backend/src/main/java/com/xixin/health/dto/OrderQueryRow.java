package com.xixin.health.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderQueryRow {
    private Integer orderId;
    private LocalDate orderDate;
    private String userId;
    private Integer hpId;
    private Integer smId;
    private Integer state;
    private String realName;
    private Integer sex;
    private String identityCard;
    private LocalDate birthday;
    private Integer userType;
    private String hospitalName;
    private String picture;
    private String telephone;
    private String address;
    private String businessHours;
    private String deadline;
    private String rule;
    private Integer hospitalState;
    private String setmealName;
    private Integer setmealType;
    private Integer price;
}
