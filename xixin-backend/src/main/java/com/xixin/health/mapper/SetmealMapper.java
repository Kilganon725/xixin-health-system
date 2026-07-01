package com.xixin.health.mapper;

import com.xixin.health.dto.SetmealDetailRow;
import com.xixin.health.po.Setmeal;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SetmealMapper {
    @Select("select * from setmeal where type = #{type} order by smId")
    List<Setmeal> findByType(@Param("type") Integer type);

    @Select("select * from setmeal where smId = #{smId}")
    Setmeal findById(@Param("smId") Integer smId);

    List<SetmealDetailRow> findDetailRows(@Param("smId") Integer smId);
}
