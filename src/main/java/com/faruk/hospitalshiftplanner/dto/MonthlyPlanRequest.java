package com.faruk.hospitalshiftplanner.dto;

import lombok.Data;

@Data
public class MonthlyPlanRequest {
    private int year;
    private int month; // 1-12
}
