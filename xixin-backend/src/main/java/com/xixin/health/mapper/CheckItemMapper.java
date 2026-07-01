package com.xixin.health.mapper;

import com.xixin.health.po.CheckItem;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface CheckItemMapper {
    @Select("select * from checkitem where ciId = #{ciId}")
    CheckItem findById(@Param("ciId") Integer ciId);
}
