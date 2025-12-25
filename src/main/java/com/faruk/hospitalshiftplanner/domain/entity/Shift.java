package com.faruk.hospitalshiftplanner.domain.entity;

import com.faruk.hospitalshiftplanner.domain.enums.ShiftType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Staff staff;

    @Column(nullable = false)
    private LocalDate shiftDate;

    @ManyToOne
    @JoinColumn(name = "day_rule_id")
    private DayRule dayRule;

    /**
     * Bu nöbetin zorluk puanı
     * (örn: hafta içi 1, hafta sonu 3, bayram 5)
     */
    private int score;
}
