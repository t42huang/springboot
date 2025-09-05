package com.movie.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Author: tina.huanght
 * @Date: 04/09/25 12:03
 */

@Controller
public class HomeController {

    @Value("${spring.application.name}")
    private String appName;

    @RequestMapping("/")
    public String index(){
        System.out.println("appName is " + appName);
        return "index.html";
    }

//    @RequestMapping("/about")
//    public String about(){
//
//    }
}
