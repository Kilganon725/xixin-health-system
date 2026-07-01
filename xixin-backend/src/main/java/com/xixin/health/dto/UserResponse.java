package com.xixin.health.dto;

import com.xixin.health.po.Users;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String userId;
    private String realName;
    private Integer sex;
    private String identityCard;
    private LocalDate birthday;
    private Integer userType;

    public static UserResponse from(Users user) {
        if (user == null) {
            return null;
        }
        return new UserResponse(user.getUserId(), user.getRealName(), user.getSex(),
                user.getIdentityCard(), user.getBirthday(), user.getUserType());
    }
}
