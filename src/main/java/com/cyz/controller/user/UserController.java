package com.cyz.controller.user;


import com.cyz.pojo.Result;
import com.cyz.pojo.User;
import com.cyz.pojo.UserDTO;
import com.cyz.service.UserService;
import com.cyz.utils.JWTUtils;
import com.cyz.utils.Md5Util;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/user/user")
@Validated
@Tag(name = "用户模块", description = "用户相关操作") // 对应分组
public class UserController {
    @Autowired
    private static RedisTemplate redisTemplate;

    @Autowired
    private UserService userService;
    /**
     * 用户注册
     * @param
     * @return
     */
    @PostMapping("/register")
    @Operation(
            summary = "注册",
            description = "传入用户DTO，返回用户的详细信息。如果用户不存在返回404。"
    )
    public Result register(@Validated@RequestBody UserDTO userDTO){
        //查询用户
        User user = new User();
        BeanUtils.copyProperties(userDTO,user);

        User user1 = userService.findByUserName(user.getUsername());
        if (user1!=null){
            return Result.error("用户已存在");
        }
        userService.register(user);
        return Result.success();
    }

    /**
     * 用户登录
     * @param
     * @return
     */
    @Operation(
            summary = "登录",
            description = "传入用户DTO，返回用户的详细信息。如果用户不存在返回404。"
    )
    @PostMapping("login")
    public Result login(@Validated@RequestBody UserDTO userDTO){

        //查询用户
        User user = new User();
        BeanUtils.copyProperties(userDTO,user);

        String passwordDTO = Md5Util.getMD5String(user.getPassword());
        User user1 = userService.findByUserName(user.getUsername());
        ///判断是否存在
        if(user1==null){
            return Result.error("用户不存在");
        }else {
            //判断密码是否正确
            String password = user1.getPassword();
            if(password.equals(passwordDTO)){
                Map<String, Object> claims = new HashMap<>();
                claims.put("id",user1.getId());
                claims.put("username",user1.getUsername());
                String token = JWTUtils.genToken(claims);
                redisTemplate.opsForValue().set(token,token,24, TimeUnit.HOURS);
                return Result.success();
            }else {
                return Result.error("密码错误");
            }
        }
    }

    @PutMapping("/update")
    @Operation(
            summary = "更新用户信息",
            description = "传入用户DTO，返回用户的详细信息。如果用户不存在返回404。"
    )
    public Result update(@Validated @RequestBody UserDTO userDTO){
        userService.update(userDTO);
        return Result.success();
    }



}
