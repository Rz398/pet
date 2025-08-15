package com.rs.e_onboarding.controller;

import com.rs.e_onboarding.Service.UserService;
import com.rs.e_onboarding.Utils.JWT;
import com.rs.e_onboarding.Utils.MD5;
import com.rs.e_onboarding.Utils.Treader;
import com.rs.e_onboarding.entity.Result;
import com.rs.e_onboarding.entity.User;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户操作控制器
 * 提供注册、登录、用户信息更新等核心功能
 * @author Alexs
 * @version V1.0
 */
@RestController
@RequestMapping("/user")   // 定义基础请求路径
@Validated  // 启用方法参数验证
public class UserCollntroller {

    @Autowired
    private UserService userService;

    /**
     * 用户注册接口
     * @param username 用户名（5-16位非空字符）
     * @param password 密码（5-16位非空字符）
     * @return 注册结果：
     *         - 成功：返回成功状态
     *         - 失败：返回"用户名已被占用"错误
     */

    @PostMapping("/register")
    public Result register(
            @Pattern(regexp = "^\\S{5,16}$", message = "用户名格式错误") String username,
            @Pattern(regexp = "^\\S{5,16}$", message = "密码格式错误") String password)
    {

        // 检查用户名是否已被注册
        User existingUser = userService.findByUserName(username);
        if (existingUser == null) {
            // 执行注册逻辑
            userService.register(username, password);
            return Result.success();
        } else {
            return Result.error("用户名已经被占用");
        }
    }

    /**
     * 用户登录接口
     * @param username 用户名（5-16位非空字符）
     * @param password 密码（5-16位非空字符）
     * @return 登录结果：
     *         - 成功：返回成功状态
     *         - 失败：返回"用户名错误"或"密码错误"
     */
    @PostMapping("/login")
    public Result<String> login(
            @Pattern(regexp = "^\\S{5,16}$", message = "用户名格式错误") String username,
            @Pattern(regexp = "^\\S{5,16}$", message = "密码格式错误") String password) {

        // 验证用户名是否存在
        User loginUser = userService.findByUserName(username);
        if (loginUser == null) {
            return (Result<String>) Result.error("用户名错误");
        }
        password = MD5.generateMD5(password);
        if (password.equals(loginUser.getPassword())){
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", loginUser.getId());
            claims.put("username", loginUser.getUsername());
            String token = JWT.genToken(claims);

            return Result.success(token);
        }
        return (Result<String>) Result.error("密码错误");
    }

    /**
     * 更新用户信息接口
     * @param user 包含更新数据的用户对象
     * @return 更新结果：
     *         - 成功：返回成功状态
     *         - 失败：返回具体错误信息
     */
    @PutMapping("/update")
    public Result update(@RequestBody @Validated User user) {
        userService.update(user);
        return Result.success();
    }
    @PatchMapping("/updatePwd")
    public Result updatePwd(@RequestBody Map<String, String> params) {
        //校验参数
        //获取参数
        String oldPwd = params.get("old_pwd");
        String newPwd = params.get("new_pwd");
        String rePwd = params.get("re_pwd");
        //检验传来的密码是否为空
        if (!StringUtils.hasLength(oldPwd) || !StringUtils.hasLength(newPwd) ||
                !StringUtils.hasLength(rePwd)
        ) {
            return Result.error("缺少必要的参数");
        }
        //校验原密码是否正确调用UserService根据用户名获取密码 再比较
        Map<String,Object> map = Treader.get();
        String username  = (String) map.get("username");
        User loginUser = userService.findByUserName(username);

        if ( !loginUser.getPassword().equals(MD5.generateMD5(oldPwd))){
            return Result.error("原密码填写不正确");
        }

        //再校验newPwd和rePwd
        if (!newPwd.equals(rePwd)){
            return Result.error("两次填写不正确");
        }

        //调用Service更新

        userService.updatePwd(newPwd);
        return Result.success();

    }

}   