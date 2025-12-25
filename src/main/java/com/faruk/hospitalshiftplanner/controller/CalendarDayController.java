package com.faruk.hospitalshiftplanner.controller;

import com.faruk.hospitalshiftplanner.domain.entity.CalendarDay;
import com.faruk.hospitalshiftplanner.dto.CalendarDayRequest;
import com.faruk.hospitalshiftplanner.service.CalendarDayService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calendar-days")
@RequiredArgsConstructor
public class CalendarDayController {

    private final CalendarDayService calendarDayService;

    @PostMapping
    public CalendarDay save(@RequestBody CalendarDayRequest request) {
        return calendarDayService.save(request);
    }
}
