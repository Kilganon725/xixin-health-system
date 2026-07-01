package com.xixin.health.mapper;

import com.xixin.health.po.Users;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UsersMapper {
    @Select("select * from users where userId = #{userId} and password = #{password}")
    Users findByUserIdAndPassword(@Param("userId") String userId, @Param("password") String password);

    @Select("select * from users where userId = #{userId}")
    Users findById(@Param("userId") String userId);

    @Select("select count(1) from users where userId = #{userId}")
    int countById(@Param("userId") String userId);

    @Insert("insert into users(userId,password,realName,sex,identityCard,birthday,userType) values(#{userId},#{password},#{realName},#{sex},#{identityCard},#{birthday},#{userType})")
    int insert(Users user);
}
