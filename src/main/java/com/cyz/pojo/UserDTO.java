package com.cyz.pojo;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserDTO {
    private Integer id;//主键ID
    @Pattern(regexp="^\\S{3,16}$",message = "用户名不符合格式")
    private String username;//用户名
    private String password;//密码
    private String nickname;//昵称
    private String email;//邮箱
    private String userPic;//用户头像地址
}
