package com.faruk.hospitalshiftplanner.domain.entity;

import com.faruk.hospitalshiftplanner.domain.enums.StaffType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StaffType type;

    /**
     * Ay sonunda adalet kontrolü için
     */
    private int totalScore;
}
