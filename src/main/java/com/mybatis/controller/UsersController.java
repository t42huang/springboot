package com.mybatis.controller;

import com.mybatis.mapper.UsersMapper;
import com.mybatis.model.Users;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Tag(name = "Users", description = "Users management APIs")
@RestController
@RequestMapping("/rest/users")
public class UsersController {

    private UsersMapper usersMapper;

    @Operation(summary = "", tags = "Users")
    @GetMapping("/all")
    public List<Users> getAll(){
        return usersMapper.selectAll();
    }
}
