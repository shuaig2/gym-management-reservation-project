package com.gym.appointment.vo;

import com.gym.appointment.entity.User;

import java.time.LocalDateTime;

public class UserView {

    private Long id;
    private String username;
    private String realName;
    private String phone;
    private String role;
    private Boolean enabled;
    private LocalDateTime createTime;

    public static UserView fromEntity(User user) {
        UserView view = new UserView();
        view.setId(user.getId());
        view.setUsername(user.getUsername());
        view.setRealName(user.getRealName());
        view.setPhone(user.getPhone());
        view.setRole(user.getRole());
        view.setEnabled(user.getEnabled());
        view.setCreateTime(user.getCreateTime());
        return view;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}
