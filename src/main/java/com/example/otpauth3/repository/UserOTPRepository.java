package com.example.otpauth3.repository;

import com.example.otpauth3.entity.UserOtp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserOTPRepository extends JpaRepository<UserOtp, Integer> {
    Optional<UserOtp> findByOtp(String otp);

}
