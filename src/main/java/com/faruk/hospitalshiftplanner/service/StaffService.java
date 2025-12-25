package com.faruk.hospitalshiftplanner.service;

import com.faruk.hospitalshiftplanner.domain.entity.Staff;
import com.faruk.hospitalshiftplanner.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StaffService {

    private final StaffRepository staffRepository;

    public List<Staff> findAll() {
        return staffRepository.findAll();
    }

    public Staff save(Staff staff) {
        staff.setTotalScore(0);
        return staffRepository.save(staff);
    }
}
