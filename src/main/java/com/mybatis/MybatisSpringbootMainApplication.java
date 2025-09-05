package com.mybatis;
import com.mybatis.mapper.UsersMapper;
import com.mybatis.model.Users;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@SpringBootApplication
public class MybatisSpringbootMainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MybatisSpringbootMainApplication.class, args);
        System.out.println("this is test");
    }
}

//
//public class MybatisSpringbootMainApplication {
//
//    public static void main(String[] args) {
////        1. load mybatis core config file, to obtain SqlSessionFactory
//        String resource = "mybatis-config.xml";
//        InputStream inputStream = null;
//        try {
//            inputStream = Resources.getResourceAsStream(resource);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
//
////        2. get sqlSession, using it to execute sql
//        SqlSession sqlSession = sqlSessionFactory.openSession();
//
////        3. execute sql
////        List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
//        UsersMapper usersMapper = sqlSession.getMapper(UsersMapper.class);
//        List<Users> users = usersMapper.selectAll();
//
//        System.out.println(users);
//
////        4. release
//        sqlSession.close();
//    }
//}