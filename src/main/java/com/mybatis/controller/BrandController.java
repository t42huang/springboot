package com.mybatis.controller;

import com.mybatis.mapper.BrandMapper;
import com.mybatis.model.Brand;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Brand", description = "Brand management APIs")
@RestController
@RequestMapping("/test/brand")
public class BrandController {

    private BrandMapper brandMapper;

    @Operation(summary = "", tags = "Brand")
    @GetMapping("/all")
    public List<Brand> getAll(){
        return brandMapper.selectAll();
    }
}
