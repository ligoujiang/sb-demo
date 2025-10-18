package com.pxy.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.pxy.dto.UserDTO;
import com.pxy.entity.User;
import com.pxy.dto.RegisterDTO;
import com.pxy.result.Result;
import com.pxy.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "用户管理")
@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:5173") //暂时解除跨域问题
public class UserController {
    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }

    @Autowired
    private UserService userService;

    /**
     * 获取验证码
     * @return
     */
    @Operation(summary = "获取验证码")
    @GetMapping("/getCode")
    public Result<String> getCode(){
        String code=userService.getCode();
        return Result.success(code);
    }
    /**
     * 用户注册
     * @param registerdto
     * @return
     */
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result register(@RequestBody RegisterDTO registerdto){
        userService.register(registerdto);
        return Result.success();
    }
    /**
     * 用户登录
     * @param userdto
     * @return
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result login(@RequestBody UserDTO userdto){
        String token=userService.login(userdto);
        return Result.success(token);
    }

    /**
     * 更新个人信息
     * @param userdto
     * @return
     */
    @Operation(summary = "更新个人信息")
    @PostMapping("/update")
    public Result update(@RequestBody UserDTO userdto){
        userService.update(userdto);
        return Result.success();
    }

    /**
     * 查询所有用户信息
     * @return
     */
    @Operation(summary="查询所有用户信息")
    @GetMapping("/list")
    public Result list() throws JsonProcessingException {
        List<User> list=userService.selectList();
        return Result.success(list);
    }
}
