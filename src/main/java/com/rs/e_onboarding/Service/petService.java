package com.rs.e_onboarding.Service;

import com.rs.e_onboarding.entity.Pet;
import com.rs.e_onboarding.entity.WeightRecord;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface petService {
    List<Pet> list();


    List<WeightRecord> and();
}
