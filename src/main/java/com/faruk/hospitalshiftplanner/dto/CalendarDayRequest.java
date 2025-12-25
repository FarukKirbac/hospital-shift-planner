package com.faruk.hospitalshiftplanner.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CalendarDayRequest {

    private LocalDate date;
    private String dayRuleCode; // HOLIDAY, HARD_DAY, WEEKEND...
}
