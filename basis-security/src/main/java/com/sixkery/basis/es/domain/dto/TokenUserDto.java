package com.sixkery.basis.es.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author sixkery
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenUserDto {
    @Schema(description = "用户名")
    private String username;

    @Schema(description = "权限")
    private List<String> permissions;


    @Schema(description = "是否保存登录")
    private Boolean saveLogin;
}
