package com.cyz.service;

import com.cyz.pojo.User;
import com.cyz.pojo.UserDTO;

public interface UserService {

    /**
     * 根据用户名查找用户
     * @param username
     * @return
     */
    User findByUserName(String username);

    /**
     * 注册
     * @param user
     */
    void register(User  user);

    /**
     * 修改用户信息
     * @param userDTO
     */
    void update(UserDTO userDTO);
}
