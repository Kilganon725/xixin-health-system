package com.xixin.health.mapper;

import com.xixin.health.po.Hospital;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface HospitalMapper {
    List<Hospital> findAll(@Param("state") Integer state);

    @Select("select * from hospital where hpId = #{hpId}")
    Hospital findById(@Param("hpId") Integer hpId);
}
