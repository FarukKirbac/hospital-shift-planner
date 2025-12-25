package com.faruk.hospitalshiftplanner.controller;

import com.faruk.hospitalshiftplanner.domain.entity.Staff;
import com.faruk.hospitalshiftplanner.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @GetMapping
    public List<Staff> getAll() {
        return staffService.findAll();
    }

    @PostMapping
    public Staff create(@RequestBody Staff staff) {
        return staffService.save(staff);
    }
}
