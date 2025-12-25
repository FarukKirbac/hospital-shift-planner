package com.faruk.hospitalshiftplanner.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AutoAssignRequest {
    private LocalDate date;
}
