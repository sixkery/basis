package com.sixkery.basis.es.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author sixkery
 * @date 2020/10/27
 */
@Data
@AllArgsConstructor
public class RoleDto {

    @Schema(description = "id")
    private String id;

    @Schema(description = "角色名 以ROLE_开头")
    private String name;

    @Schema(description = "备注")
    private String description;


}
