package com.mybatis.mapper;


import com.mybatis.model.Users;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UsersMapper {

    List<Users> selectAll();

    @Select({"select * from users_tab where id = #{id};"})
    Users selectById(Integer id);

//    @Update("update users_tab where id =#{user.getId()}")
    void updateUser(Users users);

    void addUser(Users users);


    /*
    * Mybatis 参数封装
    *  - pojo => 可以直接使用，属性名和参数占位符名称一致的
    *  - collection  => 同上
    *  - list
    *  - array
    *  - 其他类型
    * 多个参数，封装map 集合
    *  - map.put("arg0", value1)
    *  - map.put("param1", value1)
    *  - map.put("arg1", value2)
    *  - map.put("param2", value2)
    *
    * 使用@Param注解 来替换 map 集合中默认的键名(arg)
    * ParamNameResolver
    *  -----------@Param("name")， @Param("password")
    *   - map.put("name", value1)
    *  - map.put("param1", value1)
    *  - map.put("password", value2)
    *  - map.put("param2", value2)
    *
    * */
    Users select(@Param("name") String name,
                 @Param("password") String password);

    Users selectInner(Integer id);
}
