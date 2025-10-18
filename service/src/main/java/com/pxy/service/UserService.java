package com.pxy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.pxy.dto.RegisterDTO;
import com.pxy.dto.UserDTO;
import com.pxy.entity.User;

import java.util.List;

public interface UserService extends IService<User> {
    /**
     * 用户登录
     * @param userdto
     */
    String login(UserDTO userdto);

    /**
     * 用户注册
     * @param registerdto
     */
    void register(RegisterDTO registerdto);

    /**
     * 查询所有用户信息
     * @return
     */
    List<User> selectList() throws JsonProcessingException;

    /**
     * 获取验证码
     * @return
     */
    String getCode();

    /**
     * 更新个人信息
     * @param userdto
     */
    void update(UserDTO userdto);
}
