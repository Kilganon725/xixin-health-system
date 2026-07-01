package com.xixin.health.controller;

import com.xixin.health.common.ApiResponse;
import com.xixin.health.dto.CalendarResponse;
import com.xixin.health.service.CalendarService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/calendar")
public class CalendarController {
    private final CalendarService calendarService;

    public CalendarController(CalendarService calendarService) {
        this.calendarService = calendarService;
    }

    @GetMapping
    public ApiResponse<List<CalendarResponse>> calendar(@RequestParam Integer hpId,
                                                        @RequestParam Integer year,
                                                        @RequestParam Integer month) {
        return ApiResponse.success(calendarService.getCalendar(hpId, year, month));
    }
}
