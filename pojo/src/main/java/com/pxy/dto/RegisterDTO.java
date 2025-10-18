package com.pxy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDTO {
    @Schema(description = "用户名",example = "lisi")
    String name;
    @Schema(description = "密码",example = "123456")
    String password;
    @Schema(description = "验证码",example = "6666")
    String code;
}
