package com.sixkery.basis.es.domain.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author sixkery
 * @date 2020/10/27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PermissionDO {

    @Schema(description = "菜单标题")
    private String title;

    @Schema(description = "页面路径/资源链接url")
    private String path;
}
