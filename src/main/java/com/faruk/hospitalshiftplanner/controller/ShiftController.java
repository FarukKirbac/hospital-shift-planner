package com.faruk.hospitalshiftplanner.controller;

import com.faruk.hospitalshiftplanner.domain.entity.Shift;
import com.faruk.hospitalshiftplanner.domain.enums.ShiftType;
import com.faruk.hospitalshiftplanner.dto.MonthlyPlanRequest;
import com.faruk.hospitalshiftplanner.dto.ShiftResponse;
import com.faruk.hospitalshiftplanner.service.ShiftService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.faruk.hospitalshiftplanner.dto.AutoAssignRequest;

import java.time.LocalDate;

@RestController
@RequestMapping("/shifts")
@RequiredArgsConstructor
public class ShiftController {

    private final ShiftService shiftService;

    @PostMapping
    public Shift assignShift(
            @RequestParam Long staffId,
            @RequestParam String date
    ) {
        return shiftService.assignShift(
                staffId,
                LocalDate.parse(date)
        );
    }

    @PostMapping("/auto-assign")
    public ShiftResponse autoAssign(@RequestBody AutoAssignRequest request) {
        return shiftService.autoAssignShift(request.getDate());
    }


    @PostMapping("/auto-assign/month")
    public String autoAssignMonth(@RequestBody MonthlyPlanRequest request) {

        shiftService.autoAssignMonth(
                request.getYear(),
                request.getMonth()
        );

        return "Monthly shift plan created successfully";
    }

}
