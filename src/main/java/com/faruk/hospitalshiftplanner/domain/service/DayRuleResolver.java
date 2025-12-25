package com.faruk.hospitalshiftplanner.domain.service;

import com.faruk.hospitalshiftplanner.domain.entity.CalendarDay;
import com.faruk.hospitalshiftplanner.domain.entity.DayRule;
import com.faruk.hospitalshiftplanner.repository.CalendarDayRepository;
import com.faruk.hospitalshiftplanner.repository.DayRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DayRuleResolver {

    private final CalendarDayRepository calendarDayRepository;
    private final DayRuleRepository dayRuleRepository;

    public DayRule resolve(LocalDate date) {

        // 1️⃣ Manuel tanımlı gün var mı?
        return calendarDayRepository.findByDate(date)
                .map(CalendarDay::getDayRule)
                .orElseGet(() -> resolveDefaultRule(date));
    }

    private DayRule resolveDefaultRule(LocalDate date) {

        DayOfWeek dayOfWeek = date.getDayOfWeek();

        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
            return getRule("WEEKEND");
        }

        return getRule("NORMAL");
    }

    private DayRule getRule(String code) {
        return dayRuleRepository.findByCode(code)
                .orElseThrow(() ->
                        new IllegalStateException("DayRule not found: " + code)
                );
    }
}
