package com.faruk.hospitalshiftplanner.repository;

import com.faruk.hospitalshiftplanner.domain.entity.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShiftRepository extends JpaRepository<Shift, Long> {

    List<Shift> findByShiftDateBetween(LocalDate start, LocalDate end);

    boolean existsByStaffIdAndShiftDate(Long staffId, LocalDate shiftDate);

}
