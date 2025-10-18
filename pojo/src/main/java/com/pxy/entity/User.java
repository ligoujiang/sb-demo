package com.pxy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor  // 生成无参构造器
@AllArgsConstructor // 生成全参构造器
@Builder
//@TableName("user")
//@Schema(requiredProperties = {"id", "username"}, description = "用户信息")
public class User {

    @TableId(type = IdType.AUTO)  // MyBatis Plus 自增长注解
    Long id;
    @Schema(description = "用户名",example = "lisi")
    String name;
    @Schema(description = "密码",example = "123456")
    String password;
    @Schema(description = "创建时间",example = "2025")
    LocalDateTime createTime;
    @Schema(description = "更新时间",example = "2025")
    LocalDateTime updateTime;
}
