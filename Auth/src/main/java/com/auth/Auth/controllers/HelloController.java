package com.auth.Auth.controllers;

import com.auth.Auth.services.MyUserDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private MyUserDetailsService myUserDetailsService;


    @GetMapping("/")
    public String greet(HttpServletRequest request) {
        return "Hello world, " + request.getSession().getId();
    }

    @GetMapping("/users")
    public UserDetails getUserDetails(@RequestParam String userName) {
        return myUserDetailsService.loadUserByUsername(userName);
    }

}