package com.xixin.health.mapper;

import com.xixin.health.po.CheckItem;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SetmealDetailedMapper {
    @Select("select ci.* from setmealdetailed sd join checkitem ci on sd.ciId = ci.ciId where sd.smId = #{smId} order by sd.sdId")
    List<CheckItem> findCheckItemsBySmId(@Param("smId") Integer smId);
}
