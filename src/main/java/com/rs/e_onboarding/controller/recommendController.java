package com.rs.e_onboarding.controller;


import com.rs.e_onboarding.Service.recommendService;
import com.rs.e_onboarding.entity.Recommend;
import com.rs.e_onboarding.entity.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recommend")
public class recommendController {
    @Autowired
    private recommendService recommendService;

//    添加文章
    @PostMapping
    public Result add(Recommend recommend){
        recommendService.add(recommend);
        return Result.success();
    }

}
