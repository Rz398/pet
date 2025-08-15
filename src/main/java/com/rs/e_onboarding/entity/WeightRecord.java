package com.rs.e_onboarding.entity;

import lombok.Data;

import java.time.LocalDate;
@Data
public class WeightRecord {
    private Integer recordId;
    private Integer petId;
    private LocalDate recordDate;
    private Double weight;
}
