package com.gym.appointment.controller;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.dto.LoginRequest;
import com.gym.appointment.dto.RegisterRequest;
import com.gym.appointment.service.AuthService;
import com.gym.appointment.vo.UserView;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<UserView> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.success("Account created successfully.", authService.register(request));
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success("Signed in successfully.", authService.login(request));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(HttpServletRequest request) {
        authService.logout(request.getHeader("Authorization"));
        return ApiResponse.success("Signed out successfully.", null);
    }

    @GetMapping("/me")
    public ApiResponse<UserView> currentUser() {
        return ApiResponse.success(authService.currentUser());
    }
}
