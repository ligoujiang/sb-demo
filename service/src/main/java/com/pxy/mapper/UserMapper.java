package com.pxy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pxy.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名查询密码
     * @param name
     * @return
     */
    @Select("select * from user where name=#{name}")
    User selectByName(String name);
}
