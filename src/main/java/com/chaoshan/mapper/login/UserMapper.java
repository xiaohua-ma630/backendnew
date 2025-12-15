package com.chaoshan.mapper.login;

import com.chaoshan.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    /**
     * 根据手机号查询用户
     */
    User selectByPhone(@Param("phone") String phone);

    /**
     * 根据用户名查询用户
     */
    User selectByUsername(@Param("username") String username);

    /**
     * 新增用户（注册）
     */
    int insert(User user);

    /**
     * 更新用户信息
     */
    int update(User user);
}