package com.example.shipgate.mapper;

import com.example.shipgate.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT " +
            "id, " +
            "username, " +
            "password, " +
            "role, " +
            "real_name as realName, " +
            "phone, " +
            "email, " +
            "create_time as createTime, " +
            "update_time as updateTime " +
            "FROM user WHERE id = #{id}")
    User selectById(Long id);

    @Select("SELECT " +
            "id, " +
            "username, " +
            "password, " +
            "role, " +
            "real_name as realName, " +
            "phone, " +
            "email, " +
            "create_time as createTime, " +
            "update_time as updateTime " +
            "FROM user WHERE username = #{username}")
    User selectByUsername(String username);
}