package com.pxy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {
    @Schema(description = "用户名",example = "lisi",requiredMode = Schema.RequiredMode.REQUIRED)
    String name;
    @Schema(description = "密码",example = "123456",requiredMode = Schema.RequiredMode.REQUIRED)
    String password;
}
