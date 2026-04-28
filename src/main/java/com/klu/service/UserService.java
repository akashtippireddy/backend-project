package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.User;
import com.klu.repo.Userrepo;

@Service
public class UserService {

    @Autowired
    private Userrepo us;

    public String login(String email, String password, String role) {

        User user = us.findByEmailAndRole(email, role);

        if(user != null && user.getPassword().equals(password)) {
            return "Login Successful as " + role;
        }

        return "Invalid Email or Password";
    }
}