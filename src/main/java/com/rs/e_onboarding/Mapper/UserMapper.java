package com.rs.e_onboarding.Mapper;

import com.rs.e_onboarding.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper   {
    //根据用户名查询用户
    @Select("select *from users where username=#{username}")
    User findByUserName(String username);

    //添加
    @Insert("insert into users(username,password,create_time,update_time)" +
            " values (#{username},#{password},now(),now())")
    void add(String username, String password);

    //更新
    @Update("update users set nickname=#{nickname},email=#{email}," +
            "update_time=#{updateTime} where id=#{id}")
    void update(User user);

    //更新密码
    @Update("update users set password=#{newPassword},update_time=now() where id=#{id}")
    void updatePwd(String newPassword, Integer id);
}
