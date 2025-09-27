package com.example.springsecurity.demo.controller;

import com.example.springsecurity.demo.entity.User;
import com.example.springsecurity.demo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public User register(@RequestBody User user){
      return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        return userService.login(user);
    }

    @GetMapping("/home")
    public String da(HttpServletRequest req){
        System.out.println(req.getHeader("Authorization"));
        return "Home page";
    }
}
