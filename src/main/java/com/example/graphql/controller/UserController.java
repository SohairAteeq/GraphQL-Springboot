package com.example.graphql.controller;

import com.example.graphql.entity.User;
import com.example.graphql.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public boolean saveUser(@RequestBody User user){
        userService.saveUser(user);
        return true;
    }
}
