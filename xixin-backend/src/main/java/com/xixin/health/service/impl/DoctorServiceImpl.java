package com.xixin.health.service.impl;

import com.xixin.health.dto.DoctorLoginRequest;
import com.xixin.health.dto.DoctorResponse;
import com.xixin.health.dto.OrderDetailResponse;
import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.DoctorMapper;
import com.xixin.health.po.Doctor;
import com.xixin.health.service.DoctorService;
import com.xixin.health.service.OrdersService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {
    private final DoctorMapper doctorMapper;
    private final OrdersService ordersService;

    public DoctorServiceImpl(DoctorMapper doctorMapper, OrdersService ordersService) {
        this.doctorMapper = doctorMapper;
        this.ordersService = ordersService;
    }

    /** 医生登录，返回时剔除密码。 */
    @Override
    public DoctorResponse login(DoctorLoginRequest request) {
        Doctor doctor = doctorMapper.findByCodeAndPassword(request.getDocCode(), request.getPassword());
        if (doctor == null) {
            throw BusinessException.unauthorized("医生编码或密码错误");
        }
        return DoctorResponse.from(doctor);
    }

    @Override
    public List<OrderDetailResponse> listOrders(Integer state, String keyword) {
        return ordersService.listForDoctor(state == null ? 1 : state, keyword);
    }
}
