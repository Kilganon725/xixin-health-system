package com.xixin.health.mapper;

import com.xixin.health.po.CiDetailedReport;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface CiDetailedReportMapper {
    @Insert("insert into cidetailedreport(name,unit,minrange,maxrange,normalValue,normalValueString,type,`value`,isError,ciId,orderId) values(#{name},#{unit},#{minrange},#{maxrange},#{normalValue},#{normalValueString},#{type},#{value},#{isError},#{ciId},#{orderId})")
    @Options(useGeneratedKeys = true, keyProperty = "cidrId")
    int insert(CiDetailedReport detail);

    @Select("select * from cidetailedreport where orderId = #{orderId} order by ciId,cidrId")
    List<CiDetailedReport> findByOrderId(@Param("orderId") Integer orderId);

    @Select("select * from cidetailedreport where cidrId = #{cidrId} and orderId = #{orderId}")
    CiDetailedReport findByIdAndOrderId(@Param("cidrId") Integer cidrId, @Param("orderId") Integer orderId);

    @Update("update cidetailedreport set `value` = #{value}, isError = #{isError} where cidrId = #{cidrId} and orderId = #{orderId}")
    int updateValue(@Param("cidrId") Integer cidrId, @Param("orderId") Integer orderId,
                    @Param("value") String value, @Param("isError") Integer isError);
}
