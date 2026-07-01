package com.xixin.health.service.impl;

import com.xixin.health.dto.UserLoginRequest;
import com.xixin.health.dto.UserRegisterRequest;
import com.xixin.health.dto.UserResponse;
import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.UsersMapper;
import com.xixin.health.po.Users;
import com.xixin.health.service.UsersService;
import org.springframework.stereotype.Service;

@Service
public class UsersServiceImpl implements UsersService {
    private final UsersMapper usersMapper;

    public UsersServiceImpl(UsersMapper usersMapper) {
        this.usersMapper = usersMapper;
    }

    /** 用户登录，返回时剔除密码。 */
    @Override
    public UserResponse login(UserLoginRequest request) {
        Users user = usersMapper.findByUserIdAndPassword(request.getUserId(), request.getPassword());
        if (user == null) {
            throw BusinessException.unauthorized("手机号或密码错误");
        }
        return UserResponse.from(user);
    }

    @Override
    public boolean exists(String userId) {
        return usersMapper.countById(userId) > 0;
    }

    /** 用户注册，手机号重复时返回 409。 */
    @Override
    public UserResponse register(UserRegisterRequest request) {
        if (request.getSex() == null || (request.getSex() != 0 && request.getSex() != 1)) {
            throw BusinessException.badRequest("性别只能为0或1");
        }
        if (exists(request.getUserId())) {
            throw BusinessException.conflict("手机号已存在");
        }
        Users user = new Users(request.getUserId(), request.getPassword(), request.getRealName(),
                request.getSex(), request.getIdentityCard(), request.getBirthday(), request.getUserType());
        usersMapper.insert(user);
        return UserResponse.from(user);
    }

    @Override
    public UserResponse getById(String userId) {
        Users user = usersMapper.findById(userId);
        if (user == null) {
            throw BusinessException.notFound("用户不存在");
        }
        return UserResponse.from(user);
    }
}
