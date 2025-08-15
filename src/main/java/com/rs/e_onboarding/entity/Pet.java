package com.rs.e_onboarding.entity;

import lombok.Data;

import java.time.LocalDate;
@Data
public class Pet {

        private Integer id;
        private String userId;
        private String avatar;
        private String name;
        private String pettype;
        private Character gender;
        private Integer sportNumber;
        private Integer feedNumber;
        private Integer waterNumber;
        private LocalDate vaccinationDate;
        private LocalDate examinationDate;
        private LocalDate birthDate;

}
