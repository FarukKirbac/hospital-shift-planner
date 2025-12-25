package com.faruk.hospitalshiftplanner.repository;

import com.faruk.hospitalshiftplanner.domain.entity.CalendarDay;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface CalendarDayRepository extends JpaRepository<CalendarDay, Long> {

    Optional<CalendarDay> findByDate(LocalDate date);

}
