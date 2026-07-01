package com.xixin.health.service.impl;

import com.xixin.health.dto.AppointmentCount;
import com.xixin.health.dto.CalendarResponse;
import com.xixin.health.exception.BusinessException;
import com.xixin.health.mapper.HospitalMapper;
import com.xixin.health.mapper.OrdersMapper;
import com.xixin.health.po.Hospital;
import com.xixin.health.service.CalendarService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CalendarServiceImpl implements CalendarService {
    private final HospitalMapper hospitalMapper;
    private final OrdersMapper ordersMapper;

    public CalendarServiceImpl(HospitalMapper hospitalMapper, OrdersMapper ordersMapper) {
        this.hospitalMapper = hospitalMapper;
        this.ordersMapper = ordersMapper;
    }

    /** 生成请求月份每日预约容量，预约范围限定为明天起30天内。 */
    @Override
    public List<CalendarResponse> getCalendar(Integer hpId, Integer year, Integer month) {
        Hospital hospital = hospitalMapper.findById(hpId);
        if (hospital == null || hospital.getState() == null || hospital.getState() != 1) {
            throw BusinessException.notFound("正常营业医院不存在");
        }
        YearMonth ym;
        try {
            ym = YearMonth.of(year, month);
        } catch (RuntimeException ex) {
            throw BusinessException.badRequest("年月参数错误");
        }
        LocalDate monthStart = ym.atDay(1);
        LocalDate monthEnd = ym.atEndOfMonth();
        Map<LocalDate, Integer> existingMap = new HashMap<>();
        for (AppointmentCount count : ordersMapper.countByDateRange(hpId, monthStart, monthEnd)) {
            existingMap.put(count.getOrderDate(), count.getExisting());
        }
        String[] rule = hospital.getRule().split(",");
        if (rule.length != 7) {
            throw BusinessException.badRequest("医院预约规则配置错误");
        }
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDate lastBookable = LocalDate.now().plusDays(30);
        return monthStart.datesUntil(monthEnd.plusDays(1))
                .map(date -> {
                    int weekIndex = date.getDayOfWeek().getValue() % 7;
                    int total = parseCapacity(rule[weekIndex]);
                    int existing = existingMap.getOrDefault(date, 0);
                    int remainder = Math.max(total - existing, 0);
                    boolean inRange = !date.isBefore(tomorrow) && !date.isAfter(lastBookable);
                    boolean bookable = inRange && total > 0 && remainder > 0;
                    return new CalendarResponse(date.toString(), total, existing, remainder, bookable);
                })
                .toList();
    }

    private int parseCapacity(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            throw BusinessException.badRequest("医院预约规则配置错误");
        }
    }
}
