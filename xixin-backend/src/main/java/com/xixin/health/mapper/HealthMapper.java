package com.xixin.health.mapper;

import org.apache.ibatis.annotations.Select;

public interface HealthMapper {
    @Select("select 1")
    Integer ping();
}
