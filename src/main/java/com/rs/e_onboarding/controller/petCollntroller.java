package com.rs.e_onboarding.controller;

import com.rs.e_onboarding.Service.petService;
import com.rs.e_onboarding.entity.Pet;
import com.rs.e_onboarding.entity.Result;
import com.rs.e_onboarding.entity.WeightRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//文章分类

@RestController
@RequestMapping("/Pet")
public class petCollntroller {

    @Autowired
    private petService petService;
    //添加文章
//    @PostMapping
//    public Result add( Pet Pet){
//        PetService.add(Pet);
//        return Result.success();
//    }

    //查询当前用户创建的文章
    @GetMapping("user")
    public Result<List<Pet>> list(){
        List<Pet> cs = petService.list();
        return Result.success(cs);
    }
    @GetMapping("weight")
    public Result weight(){
        List<WeightRecord> cs = petService.and();
        return Result.success(cs);
    }


//    //根据id查询分类
//    @GetMapping("/detail")
//    public Result<Pet> detail(Integer id){
//        Pet c = PetService.findById(id);
//        return Result.success(c);
//    }
//    //更新文章分类
//    @PutMapping
//    public Result update(@RequestBody @Validated(Pet.Update.class) Pet Pet){
//        PetService.update(Pet);
//        return Result.success();
//    }
//    //删除文章分类
//    @DeleteMapping
//    public Result delete(Integer id){
//        PetService.delete(id);
//        return Result.success();
//    }
}
