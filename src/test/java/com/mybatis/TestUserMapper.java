package com.mybatis;

import com.mybatis.mapper.BrandMapper;
import com.mybatis.mapper.UsersMapper;
import com.mybatis.model.Brand;
import com.mybatis.model.Users;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.reflection.ParamNameResolver;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class TestUserMapper {

    @Test
    public void testSelectById(){
        Integer id = 2;

        // 1. load mybatis core config file, to obtain SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = null;
        try {
            inputStream = Resources.getResourceAsStream(resource);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2. get sqlSession, using it to execute sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3. get mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        UsersMapper usersMapper = sqlSession.getMapper(UsersMapper.class);

        // 4. execute sql
        Users user = usersMapper.selectById(id);

        System.out.println(user);

        // 5. release
        sqlSession.close();

    }


    @Test
    public void testUpdateUser(){
        Integer id = 2;
        Users user = new Users();
        user.setSalary("2000");
        user.setName("Jerry2");
        user.setPassword("test pw");
        user.setId(id);

        // 1. load mybatis core config file, to obtain SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = null;
        try {
            inputStream = Resources.getResourceAsStream(resource);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2. get sqlSession, using it to execute sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3. get mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        UsersMapper usersMapper = sqlSession.getMapper(UsersMapper.class);

        // 4. execute sql
        usersMapper.updateUser(user);
        sqlSession.commit();
        System.out.println(user);

        // 5. release
        sqlSession.close();

    }


    @Test
    public void testAddUser(){
//        Integer id = 2;
        Users user = new Users();
//        user.setSalary("110");
        user.setName("Jimmy");
        user.setPassword("test pw");

        // 1. load mybatis core config file, to obtain SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = null;
        try {
            inputStream = Resources.getResourceAsStream(resource);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2. get sqlSession, using it to execute sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3. get mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        UsersMapper usersMapper = sqlSession.getMapper(UsersMapper.class);

        // 4. execute sql
        usersMapper.addUser(user);
        sqlSession.commit();
        System.out.println(user);

        // 5. release
        sqlSession.close();

    }


    @Test
    public void testSelect(){
        // 1. load mybatis core config file, to obtain SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = null;
        try {
            inputStream = Resources.getResourceAsStream(resource);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2. get sqlSession, using it to execute sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3. get mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        UsersMapper usersMapper = sqlSession.getMapper(UsersMapper.class);

        // 4. execute sql
        Users user = usersMapper.select("tom", "123");

        System.out.println(user);

        // 5. release
        sqlSession.close();

    }

    @Test
    public void testSelectInner(){
        // 1. load mybatis core config file, to obtain SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = null;
        try {
            inputStream = Resources.getResourceAsStream(resource);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2. get sqlSession, using it to execute sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3. get mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        UsersMapper usersMapper = sqlSession.getMapper(UsersMapper.class);

        // 4. execute sql
        Users user = usersMapper.selectById(1);

        System.out.println(user);

        // 5. release
        sqlSession.close();

    }

}
