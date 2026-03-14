package com.example.otpauth3.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table
public class UserOtp {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    int otpId;
    @Column
    String otp;
    @Column
    int userId;

    public UserOtp() {
    }

    public UserOtp(int otpId, String otp, int userId) {
        this.otpId = otpId;
        this.otp = otp;
        this.userId = userId;
    }

    public UserOtp(String otp, int userId) {
        this.otp = otp;
        this.userId = userId;
    }

    public int getOtpId() {
        return otpId;
    }

    public void setOtpId(int otpId) {
        this.otpId = otpId;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserOtp userOtp = (UserOtp) o;
        return otpId == userOtp.otpId && userId == userOtp.userId && Objects.equals(otp, userOtp.otp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(otpId, otp, userId);
    }

    @Override
    public String toString() {
        return "UserOtp{" +
                "otpId=" + otpId +
                ", otp='" + otp + '\'' +
                ", userId=" + userId +
                '}';
    }
}
