package com.gym.appointment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "Username is required.")
    @Size(min = 4, max = 30, message = "Username must be between 4 and 30 characters.")
    private String username;

    @NotBlank(message = "Password is required.")
    @Size(min = 6, max = 50, message = "Password must be between 6 and 50 characters.")
    private String password;

    @NotBlank(message = "Full name is required.")
    @Size(max = 30, message = "Full name must be 30 characters or fewer.")
    private String realName;

    @NotBlank(message = "Phone number is required.")
    @Pattern(regexp = "^1\\d{10}$", message = "Phone number must be a valid 11-digit mobile number.")
    private String phone;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
