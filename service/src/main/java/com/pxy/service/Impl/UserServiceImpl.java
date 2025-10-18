package com.pxy.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pxy.context.BaseContext;
import com.pxy.dto.RegisterDTO;
import com.pxy.dto.UserDTO;
import com.pxy.entity.User;
import com.pxy.exception.AccountNotFoundException;
import com.pxy.exception.CodeRrrorException;
import com.pxy.exception.PasswordErrorException;
import com.pxy.mapper.UserMapper;
import com.pxy.service.UserService;
import com.pxy.utils.jwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,User> implements UserService {
    @Autowired
    UserMapper userMapper;
    @Autowired
    StringRedisTemplate stringRedisTemplate;
    @Autowired
    ObjectMapper objectMapper;

    /**
     * 获取验证码
     */
    @Override
    public String getCode() {
        String code = "6666";
        String pho = "18666042021";
        //将验证码存入缓存
        stringRedisTemplate.opsForValue().set("register:code:"+pho,code,1, TimeUnit.MINUTES);
        return code;
    }
    /**
     * 用户注册
     * @param registerdto
     */
    @Override
    public void register(RegisterDTO registerdto) {
        //从redis读取验证码
        String pho = "18666042021";
        String code=stringRedisTemplate.opsForValue().get("register:code:"+pho);

        //判断验证码是否正确
        if (code==null || !code.equals(registerdto.getCode())) {
            throw new CodeRrrorException("验证码错误");
        }
        //验证码正确，注册账号
        User user=User.builder()
                .name(registerdto.getName())
                .password(registerdto.getPassword())
                .build();
        userMapper.insert(user);
        System.out.println("用户注册成功");
    }

    /**
     * 用户登录
     * @param userdto
     */
    @Override
    public String login(UserDTO userdto) {

        //查询用户
        User user=userMapper.selectByName(userdto.getName());
        //判断账号是否存在
        if(user==null){
            throw new AccountNotFoundException("用户账号不存在");
        }
        //判断密码是否正确
        if(!userdto.getPassword().equals(user.getPassword())){
            throw new PasswordErrorException("用户密码错误");
        }

        //创建token，存入redis和发回客户端
        Map<String,Object> claims = new HashMap<>();
        claims.put("userId",user.getId());
        String token= jwtUtil.createJWT(claims);
        System.out.println("用户登录成功");
        return token;
    }

    /**
     * 更新个人信息
     * @param userdto
     */
    @Override
    @Transactional()
    public void update(UserDTO userdto) {

        //获取当前userId
        Long userId= BaseContext.getCurrentId();

        User user=User.builder()
                .id(userId)
                .name(userdto.getName())
                .password(userdto.getPassword())
                .updateTime(LocalDateTime.now())
                .build();
        userMapper.updateById(user);
        //删除缓存数据
        stringRedisTemplate.delete("list");
    }

    /**
     * 查询所以用户信息
     * @return
     */
    @Override
    @Transactional //保持事务一致性
    public List<User> selectList() throws JsonProcessingException {
        String key= "list";

        //查询redis是否有缓存
        List<String> userJsonList=stringRedisTemplate.opsForList().range(key, 0,-1);
        //当缓存存在时，读取缓存数据并返回
        if (userJsonList != null && !userJsonList.isEmpty()) {
            List<User> list = new ArrayList<>(userJsonList.size());
            for (String userJson : userJsonList) {
                list.add(objectMapper.readValue(userJson, User.class));
            }
            return list;
        }
        //当redis没有缓存时，查数据库并存入redis
        List<User> list=userMapper.selectList(null);
        for(User user : list){
            String json = objectMapper.writeValueAsString(user);
            stringRedisTemplate.opsForList().rightPush(key,json);
        }
        stringRedisTemplate.expire(key, 20, TimeUnit.SECONDS);
        return list;
    }
}
