package com.xixin.health.service.impl;

import com.xixin.health.dto.OrderCreateRequest;
import com.xixin.health.dto.OrderDetailResponse;
import com.xixin.health.dto.OrderQueryRow;
import com.xixin.health.dto.UserResponse;
import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.HospitalMapper;
import com.xixin.health.mapper.OrdersMapper;
import com.xixin.health.mapper.SetmealMapper;
import com.xixin.health.mapper.UsersMapper;
import com.xixin.health.po.Hospital;
import com.xixin.health.po.Orders;
import com.xixin.health.po.Setmeal;
import com.xixin.health.po.Users;
import com.xixin.health.service.OrdersService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrdersServiceImpl implements OrdersService {
    private final OrdersMapper ordersMapper;
    private final UsersMapper usersMapper;
    private final HospitalMapper hospitalMapper;
    private final SetmealMapper setmealMapper;

    public OrdersServiceImpl(OrdersMapper ordersMapper, UsersMapper usersMapper,
                             HospitalMapper hospitalMapper, SetmealMapper setmealMapper) {
        this.ordersMapper = ordersMapper;
        this.usersMapper = usersMapper;
        this.hospitalMapper = hospitalMapper;
        this.setmealMapper = setmealMapper;
    }

    /** 创建预约订单，主动校验数据库中未声明的业务关联。 */
    @Override
    @Transactional
    public OrderDetailResponse create(OrderCreateRequest request) {
        Users user = usersMapper.findById(request.getUserId());
        if (user == null) {
            throw BusinessException.notFound("用户不存在");
        }
        Hospital hospital = hospitalMapper.findById(request.getHpId());
        if (hospital == null || hospital.getState() == null || hospital.getState() != 1) {
            throw BusinessException.notFound("正常营业医院不存在");
        }
        Setmeal setmeal = setmealMapper.findById(request.getSmId());
        if (setmeal == null) {
            throw BusinessException.notFound("套餐不存在");
        }
        if (!setmeal.getType().equals(user.getSex())) {
            throw BusinessException.badRequest("套餐性别与用户性别不匹配");
        }
        validateBookableDate(request.getOrderDate());
        if (ordersMapper.countActiveByUserId(request.getUserId()) > 0) {
            throw BusinessException.conflict("该用户已有未归档预约");
        }
        int total = capacityForDate(hospital, request.getOrderDate());
        int existing = ordersMapper.countActiveByHospitalAndDate(request.getHpId(), request.getOrderDate());
        if (total <= 0 || existing >= total) {
            throw BusinessException.conflict("当日预约名额已满");
        }
        Orders order = new Orders(null, request.getOrderDate(), request.getUserId(), request.getHpId(), request.getSmId(), 1);
        ordersMapper.insert(order);
        return getById(order.getOrderId());
    }

    @Override
    public List<OrderDetailResponse> listByUser(String userId, Integer state) {
        if (usersMapper.countById(userId) == 0) {
            throw BusinessException.notFound("用户不存在");
        }
        return ordersMapper.findOrderRows(userId, state, null, null).stream().map(this::toDetail).toList();
    }

    @Override
    public List<OrderDetailResponse> listForDoctor(Integer state, String keyword) {
        return ordersMapper.findOrderRows(null, state, keyword, null).stream().map(this::toDetail).toList();
    }

    @Override
    public OrderDetailResponse getById(Integer orderId) {
        List<OrderQueryRow> rows = ordersMapper.findOrderRows(null, null, null, orderId);
        if (rows.isEmpty()) {
            throw BusinessException.notFound("订单不存在");
        }
        return toDetail(rows.get(0));
    }

    /** 取消预约采用物理删除，只允许本人删除 state=1 的订单。 */
    @Override
    @Transactional
    public void cancel(Integer orderId, String userId) {
        Orders order = ordersMapper.findById(orderId);
        if (order == null) {
            throw BusinessException.notFound("订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw BusinessException.badRequest("只能取消本人订单");
        }
        if (order.getState() == null || order.getState() != 1) {
            throw BusinessException.badRequest("只能取消待体检订单");
        }
        ordersMapper.deleteById(orderId);
    }

    private void validateBookableDate(LocalDate date) {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDate lastBookable = LocalDate.now().plusDays(30);
        if (date.isBefore(tomorrow) || date.isAfter(lastBookable)) {
            throw BusinessException.badRequest("预约日期必须是明天开始的30天内");
        }
    }

    private int capacityForDate(Hospital hospital, LocalDate date) {
        String[] rule = hospital.getRule().split(",");
        if (rule.length != 7) {
            throw BusinessException.badRequest("医院预约规则配置错误");
        }
        try {
            return Integer.parseInt(rule[date.getDayOfWeek().getValue() % 7].trim());
        } catch (NumberFormatException ex) {
            throw BusinessException.badRequest("医院预约规则配置错误");
        }
    }

    private OrderDetailResponse toDetail(OrderQueryRow row) {
        Orders order = new Orders(row.getOrderId(), row.getOrderDate(), row.getUserId(), row.getHpId(), row.getSmId(), row.getState());
        UserResponse user = new UserResponse(row.getUserId(), row.getRealName(), row.getSex(), row.getIdentityCard(), row.getBirthday(), row.getUserType());
        Hospital hospital = new Hospital(row.getHpId(), row.getHospitalName(), row.getPicture(), row.getTelephone(), row.getAddress(),
                row.getBusinessHours(), row.getDeadline(), row.getRule(), row.getHospitalState());
        Setmeal setmeal = new Setmeal(row.getSmId(), row.getSetmealName(), row.getSetmealType(), row.getPrice());
        return new OrderDetailResponse(order, user, hospital, setmeal);
    }
}
