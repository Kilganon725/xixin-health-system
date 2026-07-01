package com.xixin.health.mapper;

import com.xixin.health.po.OverallResult;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface OverallResultMapper {
    @Select("select * from overallresult where orderId = #{orderId} order by orId")
    List<OverallResult> findByOrderId(@Param("orderId") Integer orderId);

    @Delete("delete from overallresult where orderId = #{orderId}")
    int deleteByOrderId(@Param("orderId") Integer orderId);

    @Insert("insert into overallresult(title,content,orderId) values(#{title},#{content},#{orderId})")
    @Options(useGeneratedKeys = true, keyProperty = "orId")
    int insert(OverallResult result);
}
