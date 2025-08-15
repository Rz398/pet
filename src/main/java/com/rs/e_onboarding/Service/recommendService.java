package com.rs.e_onboarding.Service;

import com.rs.e_onboarding.entity.Recommend;
import org.springframework.stereotype.Service;

@Service
public interface recommendService {
    void add(Recommend recommend);
}
