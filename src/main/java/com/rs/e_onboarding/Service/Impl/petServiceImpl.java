package com.rs.e_onboarding.Service.Impl;

import com.rs.e_onboarding.Mapper.PetMapper;
import com.rs.e_onboarding.Service.petService;
import com.rs.e_onboarding.Utils.Treader;
import com.rs.e_onboarding.entity.Pet;
import com.rs.e_onboarding.entity.WeightRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class petServiceImpl implements petService {
    @Autowired
    private PetMapper petMapper;

    @Override
    public List<Pet> list() {
        //获取用户id
        Map<String,Object> map = Treader.get();
        Integer userId =(Integer) map.get("id");

        return petMapper.list(userId);
    }

    @Override
    public List<WeightRecord> and() {
        //获取用户id
        Map<String,Object> map = Treader.get();
        Integer userId =(Integer) map.get("id");

        return petMapper.weightlist(userId);

    }
}
