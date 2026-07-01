package com.xixin.health.service;

import com.xixin.health.dto.CalendarResponse;

import java.util.List;

public interface CalendarService {
    List<CalendarResponse> getCalendar(Integer hpId, Integer year, Integer month);
}
