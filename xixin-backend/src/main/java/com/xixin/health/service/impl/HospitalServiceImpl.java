package com.xixin.health.service.impl;

import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.HospitalMapper;
import com.xixin.health.po.Hospital;
import com.xixin.health.service.HospitalService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalServiceImpl implements HospitalService {
    private final HospitalMapper hospitalMapper;

    public HospitalServiceImpl(HospitalMapper hospitalMapper) {
        this.hospitalMapper = hospitalMapper;
    }

    @Override
    public List<Hospital> list(Integer state) {
        return hospitalMapper.findAll(state == null ? 1 : state);
    }

    @Override
    public Hospital getById(Integer hpId) {
        Hospital hospital = hospitalMapper.findById(hpId);
        if (hospital == null) {
            throw BusinessException.notFound("医院不存在");
        }
        return hospital;
    }
}
