package com.rs.e_onboarding.Mapper;

import com.rs.e_onboarding.entity.Pet;
import com.rs.e_onboarding.entity.WeightRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PetMapper {
    @Select("SELECT * FROM pets;")
    List<Pet> list(Integer userId);


    @Select("SELECT *\n" +
            "FROM weight_records\n"
            )
    List<WeightRecord> weightlist(Integer userId);
}
