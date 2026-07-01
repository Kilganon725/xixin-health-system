package com.xixin.health.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UserRegisterRequest {
    @Pattern(regexp = "\\d{11}", message = "手机号必须为11位数字")
    private String userId;
    @NotBlank(message = "密码不能为空")
    private String password;
    @NotBlank(message = "真实姓名不能为空")
    private String realName;
    @NotNull(message = "性别不能为空")
    private Integer sex;
    @Size(min = 18, max = 18, message = "身份证号长度必须为18")
    private String identityCard;
    @NotNull(message = "出生日期不能为空")
    private LocalDate birthday;
    @NotNull(message = "用户类型不能为空")
    private Integer userType;
}
