package com.faruk.hospitalshiftplanner.dto;

import java.time.LocalDate;

public record ShiftResponse(
        Long shiftId,
        Long staffId,
        String staffName,
        LocalDate date,
        String dayRuleCode,
        int score
) {}
