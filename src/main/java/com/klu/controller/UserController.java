package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.User;
import com.klu.service.UserService;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    @Autowired
    UserService us;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        return us.login(
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );
    }
}