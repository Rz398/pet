package com.rs.e_onboarding.Service.Impl;


import com.rs.e_onboarding.Mapper.recommendMapper;
import com.rs.e_onboarding.Service.recommendService;
import com.rs.e_onboarding.entity.Recommend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class recommendServiceImpl implements recommendService {

    @Autowired
    private recommendMapper recommendMapper;

    @Override
    public void add(Recommend recommend) {

    }
}
