package com.cyz.mapper;

import com.cyz.annotation.AutoFill;
import com.cyz.pojo.OperationType;
import com.cyz.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {


    /**
     * 根据用户名查询用户
     * @param username
     * @return
     */
    @Select("select * from user where username= #{username}")
    User findByUserName(String username);


    /**
     *  注册
     * @param user
     */
    @AutoFill(value = OperationType.INSERT)
    @Insert("insert into user(username,password,create_time,update_time) " +
            "values(#{username},#{password},#{createTime},#{updateTime})")
    void register(User user);

    /**
     * 修改
     * @param user 传入的用户参数
     */
    @AutoFill(value = OperationType.UPDATE)
    @Insert("update user set username=#{username},password=#{password},update_time=#{updateTime} where id=#{id}")
    void update(User user);
}
