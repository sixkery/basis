package com.sixkery.basis.admin.web.dto.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author sixkery
 * @date 2020/12/7
 */
@Data
public class UserDTO {

    @Schema(description = "用户名")
    private String username;


    @Schema(description = "用户名")
    private String password;

    private String nickname;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "联系电话")
    private String phoneNumber;

    @Schema(description = "状态 0锁定 1有效")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改时间")
    private LocalDateTime modifiedTime;

    @Schema(description = "性别 0男 1女 2保密")
    private Integer sex;


    @Schema(description = "0:超级管理员，1：系统用户")
    private Integer type;

    private LocalDateTime birth;

    @Schema(description = "部门id")
    private Long departmentId;

}
