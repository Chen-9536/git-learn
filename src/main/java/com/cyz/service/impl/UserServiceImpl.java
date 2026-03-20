package com.cyz.service.impl;


import com.cyz.mapper.UserMapper;
import com.cyz.pojo.User;
import com.cyz.pojo.UserDTO;
import com.cyz.service.UserService;
import com.cyz.utils.Md5Util;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 根据用户名查询用户
     * @param username
     * @return
     */
    public User findByUserName(String username) {
        return userMapper.findByUserName(username);
    }

    /**
     *  注册
     * @param user
     */
    public void register(User user) {
        //加密
        String password = user.getPassword();
        password = Md5Util.getMD5String(password);
        user.setPassword( password);
        //注册
        userMapper.register(user);
    }

    /**
     * 修改
     * @param userDTO
     */
    public void update(UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO,user);
        userMapper.update(user);

    }


}
