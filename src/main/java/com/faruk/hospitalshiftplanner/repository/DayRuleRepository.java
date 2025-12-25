package com.faruk.hospitalshiftplanner.repository;

import com.faruk.hospitalshiftplanner.domain.entity.DayRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DayRuleRepository extends JpaRepository<DayRule, Long> {

    Optional<DayRule> findByCode(String code);
}
