package com.sixkery.basis.admin.web.controller;


import com.github.pagehelper.PageInfo;
import com.sixkery.basis.admin.domain.entity.system.UserDO;
import com.sixkery.basis.admin.service.UserService;
import com.sixkery.basis.admin.web.dto.form.UserDTO;
import com.sixkery.basis.admin.web.dto.form.UserFormDTO;
import com.sixkery.response.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author sixkery
 * @since 2020-11-27
 */
    @Tag(name = "系统用户接口")
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @Operation(summary = "登录", description = "登录")
    @PostMapping("/login")
    public ApiResponses<UserDTO> login(@RequestBody UserDTO userDTO) {
        return ApiResponses.ok(userService.login(userDTO));
    }

    @Operation(summary = "用户列表", description = "查询所有用户信息")
    @GetMapping("/findAll")
    public ApiResponses<PageInfo<UserDO>> findAll() {
        return ApiResponses.ok(userService.findAll());
    }


    @Operation(summary = "查询单个用户", description = "根据ID查询单个用户")
    @GetMapping("/{id}")
    public ApiResponses findOne(@PathVariable("id") Long id) {

        UserDO userDO = userService.getById(id);
        UserDTO userDto = new UserDTO();
        BeanUtils.copyProperties(userDO, userDto);
        return ApiResponses.ok(userDto);
    }

    @Operation(summary = "新增用户", description = "新增用户")
    @PostMapping("/insert")
    public ApiResponses insert(@RequestBody UserFormDTO userForm) {

        return ApiResponses.ok();
    }
}

