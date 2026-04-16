package com.gym.appointment.service;

import com.gym.appointment.common.LoginUser;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenService {

    private final Map<String, LoginUser> tokenStore = new ConcurrentHashMap<>();

    public String createToken(LoginUser loginUser) {
        String token = UUID.randomUUID().toString().replace("-", "");
        tokenStore.put(token, loginUser);
        return token;
    }

    public LoginUser getLoginUser(String token) {
        return tokenStore.get(token);
    }

    public void removeToken(String token) {
        tokenStore.remove(token);
    }
}
