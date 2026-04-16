package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.common.LoginUser;
import com.gym.appointment.dto.LoginRequest;
import com.gym.appointment.dto.RegisterRequest;
import com.gym.appointment.entity.User;
import com.gym.appointment.repository.UserRepository;
import com.gym.appointment.util.PasswordUtil;
import com.gym.appointment.vo.UserView;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final TokenService tokenService;

    public AuthService(UserRepository userRepository, TokenService tokenService) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
    }

    public UserView register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException("Username already exists.");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(PasswordUtil.encode(request.getPassword()));
        user.setRealName(request.getRealName());
        user.setPhone(request.getPhone());
        user.setRole("USER");
        user.setEnabled(true);
        return UserView.fromEntity(userRepository.save(user));
    }

    public Map<String, Object> login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("Invalid username or password."));
        if (!PasswordUtil.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("Invalid username or password.");
        }
        if (!Boolean.TRUE.equals(user.getEnabled())) {
            throw new BusinessException("This account has been disabled.");
        }
        LoginUser loginUser = new LoginUser(user.getId(), user.getUsername(), user.getRole());
        String token = tokenService.createToken(loginUser);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", UserView.fromEntity(user));
        return data;
    }

    public void logout(String authorization) {
        if (authorization != null && authorization.startsWith("Bearer ")) {
            tokenService.removeToken(authorization.substring(7));
        }
    }

    public UserView currentUser() {
        Long userId = AuthContext.requireLogin().getUserId();
        User user = userRepository.findById(userId).orElseThrow(() -> new BusinessException("User not found."));
        return UserView.fromEntity(user);
    }
}
