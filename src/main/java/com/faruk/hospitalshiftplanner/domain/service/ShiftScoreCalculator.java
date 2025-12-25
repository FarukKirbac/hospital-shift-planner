package com.faruk.hospitalshiftplanner.domain.service;

import com.faruk.hospitalshiftplanner.domain.entity.DayRule;
import com.faruk.hospitalshiftplanner.domain.enums.ShiftType;
import org.springframework.stereotype.Component;

@Component
public class ShiftScoreCalculator {

    private static final int BASE_SCORE = 10;

    public int calculateScore(DayRule dayRule) {
        return BASE_SCORE * dayRule.getScoreMultiplier();
    }
}
