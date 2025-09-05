package com.mybatis.mapper;


import com.mybatis.model.Brand;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface BrandMapper {
    /*
     * 查询所有
     * */
    List<Brand> selectAll();

    /*
     * 查看详情，根据id
     * */
    Brand selectById(Integer id);

    /*
     * 条件查询
     * 1. 散装参数，
     * 2. 对象参数，对象属性名和参数占位符一致
     * 3. map集合
     * */
    List<Brand> selectByCondition(
            @Param("status") int status,
            @Param("companyName") String companyName,
            @Param("brandName") String brandName
    );

    List<Brand> selectByCondition(Brand brand);
    List<Brand> selectByCondition(Map map);

    // 单挑钱动态sql
    List<Brand> selectByConditionSingle(Brand brand);

    void addBrand(Brand brand);

    int updateBrand(Brand brand);

    void deleteById(Integer id);

    void deleteByIds(int[] ids);
}
