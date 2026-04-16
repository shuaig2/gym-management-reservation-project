package com.gym.appointment.common;

public final class AuthContext {

    private static final ThreadLocal<LoginUser> HOLDER = new ThreadLocal<>();

    private AuthContext() {
    }

    public static void set(LoginUser loginUser) {
        HOLDER.set(loginUser);
    }

    public static LoginUser get() {
        return HOLDER.get();
    }

    public static LoginUser requireLogin() {
        LoginUser loginUser = HOLDER.get();
        if (loginUser == null) {
            throw new BusinessException("Please sign in first.");
        }
        return loginUser;
    }

    public static void clear() {
        HOLDER.remove();
    }
}
