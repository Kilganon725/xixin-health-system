package com.xixin.health.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    private String userId;
    private String password;
    private String realName;
    private Integer sex;
    private String identityCard;
    private LocalDate birthday;
    private Integer userType;
}
