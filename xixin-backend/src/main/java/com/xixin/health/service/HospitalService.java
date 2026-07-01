package com.xixin.health.service;

import com.xixin.health.po.Hospital;

import java.util.List;

public interface HospitalService {
    List<Hospital> list(Integer state);

    Hospital getById(Integer hpId);
}
