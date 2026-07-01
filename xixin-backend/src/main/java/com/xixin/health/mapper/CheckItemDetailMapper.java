package com.xixin.health.mapper;

import com.xixin.health.po.CheckItemDetail;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CheckItemDetailMapper {
    @Select("select * from checkitemdetail where ciId = #{ciId} order by cdId")
    List<CheckItemDetail> findByCiId(@Param("ciId") Integer ciId);
}
