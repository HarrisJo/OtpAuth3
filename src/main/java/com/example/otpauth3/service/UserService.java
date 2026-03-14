package com.example.otpauth3.service;

import com.example.otpauth3.entity.User;
import com.example.otpauth3.entity.UserOtp;
import com.example.otpauth3.repository.UserOTPRepository;
import com.example.otpauth3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UserService {
    UserRepository userRepository;
    UserOTPRepository userOTPRepository;
    JavaMailSender javaMailSender;
    @Autowired
    public UserService(UserRepository userRepository,  UserOTPRepository userOTPRepository, JavaMailSender javaMailSender) {
        this.userRepository = userRepository;
        this.userOTPRepository = userOTPRepository;
        this.javaMailSender = javaMailSender;
    }

    public void register(User user) {
        userRepository.save(user);
    }

    public boolean loginAndGenerateOTP(String email, String password) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return false;
        }

        if (!user.getPassword().equals(password)) {
            return false;
        }

        int otpNum = new Random().nextInt(100000, 1000000);
        String otp = String.valueOf(otpNum);

        UserOtp userOtp = new UserOtp();
        userOtp.setOtp(otp);
        userOtp.setUserId(user.getId());
        userOTPRepository.save(userOtp);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Your Otp Code");
        message.setText("Your Otp code is " + otp);
        javaMailSender.send(message);

        return true;
    }

    public boolean verifyOtp(String otp) {
        UserOtp userOtp = userOTPRepository.findByOtp(otp).orElse(null);
        return userOtp != null;
    }
}
