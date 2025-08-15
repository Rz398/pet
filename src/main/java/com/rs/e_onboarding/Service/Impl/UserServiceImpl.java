package com.rs.e_onboarding.Service.Impl;


import com.rs.e_onboarding.Mapper.UserMapper;
import com.rs.e_onboarding.Service.UserService;
import com.rs.e_onboarding.Utils.MD5;
import com.rs.e_onboarding.Utils.Treader;
import com.rs.e_onboarding.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

//方法实现类

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    //根据用户名查询用户
    @Override
    public User findByUserName(String username) {
        User u= userMapper.findByUserName(username);
        return u;
    }

    //注册
    @Override
    public void register(String username, String password) {
        //密码加密
        String md5String = MD5.generateMD5(password);

        //添加
        userMapper.add(username,md5String);



    }


    //更新
    @Override
    public void update(User user) {
        user.setUpdateTime(LocalDateTime.now());
        userMapper.update(user);
    }
    //更新用户头像

    //更新密码
    @Override
    public void updatePwd(String newPwd) {
        Map<String,Object> map = Treader.get();
        Integer id =(Integer) map.get("id");
        userMapper.updatePwd(MD5.generateMD5(newPwd),id);
    }


}



