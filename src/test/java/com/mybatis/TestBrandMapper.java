package com.mybatis;

import com.mybatis.mapper.BrandMapper;
import com.mybatis.mapper.UsersMapper;
import com.mybatis.model.Brand;
import com.mybatis.model.Users;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class TestBrandMapper {
    @Test
    public void testSelectAll(){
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
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql
        List<Brand> brands = brandMapper.selectAll();

        System.out.println(brands);

        // 5. release
        sqlSession.close();
    }


    @Test
    public void testSelectById(){

//        接受参数
        int id = 1;

        //        1. load mybatis core config file, to obtain SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = null;
        try {
            inputStream = Resources.getResourceAsStream(resource);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

//        2. get sqlSession, using it to execute sql
        SqlSession sqlSession = sqlSessionFactory.openSession();

//        3. execute sql
//        List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
        Brand brand = brandMapper.selectById(id);

        System.out.println(brand);

//        4. release
        sqlSession.close();
    }

    @Test
    public void testSelectByCondition_0(){

        // 接受参数
        int id = 1;
        int status = 1;
        String companyName = "huawei";
        String brandName = "huawei";

        // 处理参数
        companyName = "%" + companyName + "%";
        brandName = "%" + brandName + "%";

        // 2.封装对象
        Brand brand = new Brand();
        brand.setStatus(status);
        brand.setCompanyName(companyName);
        brand.setBrandName(brandName);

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

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
        List<Brand> brands = brandMapper.selectByCondition(brand);

        System.out.println(brands);

        // 5. release
        sqlSession.close();
    }


    @Test
    public void testSelectByCondition(){

        // 接受参数
        int id = 1;
        int status = 1;
        String companyName = "huawei";
        String brandName = "huawei";

        // 处理参数
        companyName = "%" + companyName + "%";
        brandName = "%" + brandName + "%";

        // 2.封装对象
//        Brand brand = new Brand();
//        brand.setStatus(status);
//        brand.setCompanyName(companyName);
//        brand.setBrandName(brandName);
        Map map = new HashMap();
//        map.put("status", status);
//        map.put("companyName", companyName);
        map.put("brandName", brandName);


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

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
        // List<Brand> brands = brandMapper.selectByCondition(brand);

        // 4.2, by object
        List<Brand> brands = brandMapper.selectByCondition(map);

        System.out.println(brands);

        // 5. release
        sqlSession.close();
    }

    @Test
    public void testSelectByConditionSingle(){

        // 接受参数
        int id = 1;
        int status = 1;
        String companyName = "huawei";
        String brandName = "huawei";

        // 处理参数
        companyName = "%" + companyName + "%";
        brandName = "%" + brandName + "%";

        // 2.封装对象
        Brand brand = new Brand();
//        brand.setStatus(status);
//        brand.setCompanyName(companyName);
//        brand.setBrandName(brandName);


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

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
         List<Brand> brands = brandMapper.selectByCondition(brand);


        System.out.println(brands);

        // 5. release
        sqlSession.close();
    }

    @Test
    public void testAddBrand(){

        // 接受参数
//        int id = 1;
        int status = 1;
        String companyName = "oppo";
        String brandName = "oppo";
        String description = "camera upgrade";
        String ordered = "100";

        // 2.封装对象
        Brand brand = new Brand();
        brand.setStatus(status);
        brand.setCompanyName(companyName);
        brand.setBrandName(brandName);
        brand.setOrdered(ordered);
        brand.setDescription(description);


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
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
        brandMapper.addBrand(brand);
        sqlSession.commit();
        System.out.println(brand.getId());

        // 5. release
        sqlSession.close();
    }


    @Test
    public void testUpdateBrand(){

        // 接受参数
        int id = 7;
        int status = 0;
        String companyName = "oppo";
        String brandName = "oppo mini";
        String description = "update test mini";
        String ordered = "600";


        // 2.封装对象
        Brand brand = new Brand();
        brand.setStatus(status);
//        brand.setCompanyName(companyName);
        brand.setBrandName(brandName);
        brand.setOrdered(ordered);
        brand.setDescription(description);
        brand.setId(id);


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
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
        brandMapper.updateBrand(brand);
        sqlSession.commit();
        System.out.println(brand.getId());

        // 5. release
        sqlSession.close();
    }
//https://www.bilibili.com/video/BV1MT4y1k7wZ?p=11&spm_id_from=pageDriver&vd_source=f116c61cc571ddff5d222e9ff24829f7

    @Test
    public void testDeleteBrandById(){

        // 接受参数
        int id = 6;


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
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
        brandMapper.deleteById(id);

        // 5. release
        sqlSession.close();
    }

    @Test
    public void testDeleteBrandByIds(){

        // 接受参数
        int[] ids = {3,7};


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
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3. mapper object
        // List<Users> users = sqlSession.selectList("test.selectAll"); // 依赖于这些值，使用mapper 代理来解决这个问题
        BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);

        // 4. execute sql

        // 4.1. @param
        // List<Brand> brands = brandMapper.selectByCondition(status, companyName, brandName);

        // 4.2, by object
        brandMapper.deleteByIds(ids);

        // 5. release
        sqlSession.close();
    }

}
