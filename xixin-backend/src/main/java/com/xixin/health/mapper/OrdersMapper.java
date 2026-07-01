package com.xixin.health.mapper;

import com.xixin.health.dto.OrderQueryRow;
import com.xixin.health.dto.AppointmentCount;
import com.xixin.health.po.Orders;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

public interface OrdersMapper {
    @Insert("insert into orders(orderDate,userId,hpId,smId,state) values(#{orderDate},#{userId},#{hpId},#{smId},#{state})")
    @Options(useGeneratedKeys = true, keyProperty = "orderId")
    int insert(Orders order);

    @Select("select * from orders where orderId = #{orderId}")
    Orders findById(@Param("orderId") Integer orderId);

    @Select("select count(1) from orders where userId = #{userId} and state = 1")
    int countActiveByUserId(@Param("userId") String userId);

    @Select("select count(1) from orders where hpId = #{hpId} and orderDate = #{orderDate} and state = 1")
    int countActiveByHospitalAndDate(@Param("hpId") Integer hpId, @Param("orderDate") LocalDate orderDate);

    @Delete("delete from orders where orderId = #{orderId}")
    int deleteById(@Param("orderId") Integer orderId);

    @Update("update orders set state = #{state} where orderId = #{orderId}")
    int updateState(@Param("orderId") Integer orderId, @Param("state") Integer state);

    List<OrderQueryRow> findOrderRows(@Param("userId") String userId, @Param("state") Integer state,
                                      @Param("keyword") String keyword, @Param("orderId") Integer orderId);

    List<AppointmentCount> countByDateRange(@Param("hpId") Integer hpId, @Param("start") LocalDate start,
                                            @Param("end") LocalDate end);
}
