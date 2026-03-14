package com.example.otpauth3.controller;

import com.example.otpauth3.entity.User;
import com.example.otpauth3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String index() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        userService.register(user);
        return "login";
    }

    @GetMapping("/login")
    public String displayLoginPage(){
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email, @RequestParam String password) {
        boolean status = userService.loginAndGenerateOTP(email, password);
        if (status) {
            return "otp";
        }  else {
            return "login-failed";
        }
    }

    @PostMapping("/verifyotp")
    public String verifyOTP(@RequestParam String otp) {
        boolean status = userService.verifyOtp(otp);
        if (status) {
            return "welcome";
        } else {
            return "login-failed";
        }
    }
}
