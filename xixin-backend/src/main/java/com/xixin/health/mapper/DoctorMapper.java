package com.xixin.health.mapper;

import com.xixin.health.po.Doctor;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface DoctorMapper {
    @Select("select * from doctor where docCode = #{docCode} and password = #{password}")
    Doctor findByCodeAndPassword(@Param("docCode") String docCode, @Param("password") String password);
}
