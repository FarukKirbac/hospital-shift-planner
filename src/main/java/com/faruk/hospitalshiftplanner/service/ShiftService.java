package com.faruk.hospitalshiftplanner.service;

import com.faruk.hospitalshiftplanner.domain.entity.DayRule;
import com.faruk.hospitalshiftplanner.domain.entity.Shift;
import com.faruk.hospitalshiftplanner.domain.entity.Staff;
import com.faruk.hospitalshiftplanner.domain.enums.ShiftType;
import com.faruk.hospitalshiftplanner.domain.service.ShiftScoreCalculator;
import com.faruk.hospitalshiftplanner.dto.ShiftResponse;
import com.faruk.hospitalshiftplanner.repository.ShiftRepository;
import com.faruk.hospitalshiftplanner.repository.StaffRepository;
import com.faruk.hospitalshiftplanner.domain.service.DayRuleResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShiftService {

    private final ShiftRepository shiftRepository;
    private final StaffRepository staffRepository;
    private final ShiftScoreCalculator scoreCalculator;
    private final DayRuleResolver dayRuleResolver;

    @Transactional
    public Shift assignShift(Long staffId, LocalDate date) {

        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new RuntimeException("Staff not found"));

        DayRule dayRule = dayRuleResolver.resolve(date);

        int score = scoreCalculator.calculateScore(dayRule);

        Shift shift = Shift.builder()
                .staff(staff)
                .shiftDate(date)
                .dayRule(dayRule)
                .score(score)
                .build();

        staff.setTotalScore(staff.getTotalScore() + score);

        staffRepository.save(staff);
        return shiftRepository.save(shift);
    }



    private static final int BASE_SCORE = 10;//şimdilik ekledim
    @Transactional
    public ShiftResponse autoAssignShift(LocalDate date) {

        DayRule dayRule = dayRuleResolver.resolve(date);
        Staff selected = selectStaff(date);

        int score = BASE_SCORE * dayRule.getScoreMultiplier();

        Shift shift = Shift.builder()
                .staff(selected)
                .shiftDate(date)
                .dayRule(dayRule)
                .score(score)
                .build();

        selected.setTotalScore(selected.getTotalScore() + score);

        staffRepository.save(selected);
        Shift saved = shiftRepository.save(shift);

        return new ShiftResponse(
                saved.getId(),
                selected.getId(),
                selected.getName(),
                saved.getShiftDate(),
                saved.getDayRule().getCode(),
                saved.getScore()
        );
    }


    private Staff selectStaff(LocalDate date) {

        List<Staff> candidates = staffRepository.findAll()
                .stream()
                .filter(staff -> !hasShiftPreviousDay(staff.getId(), date))
                .toList();

        return candidates.stream()
                .min(Comparator.comparingInt(Staff::getTotalScore))
                .orElseThrow(() -> new RuntimeException("Uygun personel bulunamadı"));
    }




    private boolean hasShiftPreviousDay(Long staffId, LocalDate date) {
        return shiftRepository.existsByStaffIdAndShiftDate(
                staffId,
                date.minusDays(1)
        );
    }

    @Transactional
    public void autoAssignMonth(int year, int month) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        LocalDate current = start;

        while (!current.isAfter(end)) {
            autoAssignShift(current);
            current = current.plusDays(1);
        }
    }

}
