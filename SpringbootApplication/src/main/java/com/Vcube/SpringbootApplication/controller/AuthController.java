package com.Vcube.SpringbootApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Vcube.SpringbootApplication.model.User;
import com.Vcube.SpringbootApplication.service.AuthService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

	  @Autowired
	    private AuthService authService;

	    @PostMapping("/login")
	    public String login(@RequestBody User user) {

	        boolean isAuthenticated =
	                authService.login(user.getUsername(), user.getPassword());

	        if (isAuthenticated) {
	            return "LOGIN_SUCCESS";
	            
	        } else {
	            return "INVALID_CREDENTIALS";
	        }
	    }
}