package com.rs.e_onboarding.Service;


import com.rs.e_onboarding.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    //查询用户用户名
    User findByUserName(String username);
    //注册用户
    void register(String username, String password);
    //更新用户数据
    void update(User user);
    //更新密码
    void updatePwd(String newPwd);
}