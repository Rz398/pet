//package com.rs.e_onboarding.controller;
//
//
//import com.rs.e_onboarding.Service.UserService;
//import com.rs.e_onboarding.entity.Result;
//import com.rs.e_onboarding.entity.User;
//import jakarta.validation.constraints.Pattern;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//
//
////用户登录
//
////访问启动路径收写书写想要完成什么内容动作
//
//@RestController     //
//@RequestMapping("/user")   //请求映射路径
//@Validated
//public class UserController {
//
//    @Autowired
//    private UserService userService;
////    @Autowired
//
//
//    //register 注册
//    @PostMapping("/register")
//    public Result register(@RequestBody @Pattern(regexp = "^\\S{5,16}$") String username,
//                           @Pattern(regexp = "^\\S{5,16}$") String password) {
//        //查询用户是否被占用
//        User u = userService.findByUserName(username);
//        if (u == null) {
//            //没有占用
//            //注册用户
//            userService.register( username, password);
//            return Result.success();
//        } else {
//            //else 被占用了
//            return Result.error("用户名已经被占用");
//        }
//    }
//
//    //login 登录
//    @PostMapping("/login")
//    public Result<String> login(@RequestBody @Pattern(regexp = "^\\S{5,16}$") String username,
//                                @Pattern(regexp = "^\\S{5,16}$") String password) {
//        //查询用户是否被占用
//        User loginUser = userService.findByUserName(username);
//        if (loginUser == null) {
//            //用户没有注册
//            return (Result<String>) Result.error("用户名错误");
//        }
//
//        //用户已经注册 准备验证密码是否正确
////        if (MD5Util.generateMD5(password).equals(loginUser.getPassword())) {
////            //登录成功 生成token JWT令牌
////            Map<String, Object> claims = new HashMap<>();
////            claims.put("id", loginUser.getId());
////            claims.put("username", loginUser.getUsername());
////            String token = JwtUtil.genToken(claims);
////            //把token存储到redis中
////            ValueOperations<String,String> operations =stringRedisTemplate.opsForValue();
////            operations.set(token, token, 36000000);
////
////            return Result.success(token);
//        return Result.success();
//
////        }
//        //登录失败
////        return (Result<String>) Result.error("密码错误");
//    }
//
////    //查询用户名下的信息
////    @GetMapping("/userinfo")
////    public Result<User> UserInfo(/*@RequestHeader(name = "Authorization") String token*/) {
////        //根据用户名查询用户
////        //解析token
//////        Map<String, Object> map = JwtUtil.parseToken(token);
//////        String username = (String) map.get("username");
////
////        Map<String, Object> map = ThreadLocalUtil.get();
////        String username = (String) map.get("username");
////        User user = userService.findByUserName(username);
////        return Result.success(user);
////    }
//
//    //更新用户数据
//    @PutMapping("/update")
//    public Result update(@RequestBody @Validated User user) {
//        userService.update(user);
//        return Result.success();
//
//    }
//
////    //更新用户头像
////    @PatchMapping("/updateAvatar")
////    public Result updateAvatar(@RequestParam @URL String avatarUrl) {
////        userService.updateAvatar(avatarUrl);
////        return Result.success();
////
////    }
//
////    //更新密码
////    @PatchMapping("/updatePwd")
////    public Result updatePwd(@RequestBody Map<String, String> params,
////                            @RequestHeader("Authorization") String token) {
////        //校验参数
////        //获取参数
////        String oldPwd = params.get("old_pwd");
////        String newPwd = params.get("new_pwd");
////        String rePwd = params.get("re_pwd");
////        //检验传来的密码是否为空
////        if (!StringUtils.hasLength(oldPwd) || !StringUtils.hasLength(newPwd) ||
////                !StringUtils.hasLength(rePwd)
////        ) {
////            return Result.error("缺少必要的参数");
////        }
////        //校验原密码是否正确调用UserService根据用户名获取密码 再比较
////        Map<String,Object> map = ThreadLocalUtil.get();
////        String username  = (String) map.get("username");
////        User loginUser = userService.findByUserName(username);
////
////        if ( !loginUser.getPassword().equals(MD5Util.generateMD5(oldPwd))){
////            return Result.error("原密码填写不正确");
////        }
////
////        //再校验newPwd和rePwd
////        if (!newPwd.equals(rePwd)){
////            return Result.error("原密码填写不正确");
////        }
////
////        //调用Service更新
////
////        userService.updatePwd(newPwd);
////
////        //删除redis中的token
////        ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();
////        operations.getOperations().delete(token);
////        return Result.success();
////    }
//
//}
