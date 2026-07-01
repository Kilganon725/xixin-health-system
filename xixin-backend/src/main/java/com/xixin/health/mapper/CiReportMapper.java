package com.xixin.health.mapper;

import com.xixin.health.po.CiReport;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface CiReportMapper {
    @Insert("insert into cireport(ciId,ciName,orderId) values(#{ciId},#{ciName},#{orderId})")
    @Options(useGeneratedKeys = true, keyProperty = "cirId")
    int insert(CiReport report);

    @Select("select * from cireport where orderId = #{orderId} order by cirId")
    List<CiReport> findByOrderId(@Param("orderId") Integer orderId);

    @Select("select count(1) from cireport where orderId = #{orderId}")
    int countByOrderId(@Param("orderId") Integer orderId);
}
