package com.faruk.hospitalshiftplanner.service;

import com.faruk.hospitalshiftplanner.domain.entity.CalendarDay;
import com.faruk.hospitalshiftplanner.domain.entity.DayRule;
import com.faruk.hospitalshiftplanner.dto.CalendarDayRequest;
import com.faruk.hospitalshiftplanner.repository.CalendarDayRepository;
import com.faruk.hospitalshiftplanner.repository.DayRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CalendarDayService {

    private final CalendarDayRepository calendarDayRepository;
    private final DayRuleRepository dayRuleRepository;

    @Transactional
    public CalendarDay save(CalendarDayRequest request) {

        DayRule dayRule = dayRuleRepository.findByCode(request.getDayRuleCode())
                .orElseThrow(() -> new RuntimeException("DayRule not found"));

        CalendarDay calendarDay = calendarDayRepository.findByDate(request.getDate())
                .orElse(
                        CalendarDay.builder()
                                .date(request.getDate())
                                .build()
                );

        calendarDay.setDayRule(dayRule);

        return calendarDayRepository.save(calendarDay);
    }
}
