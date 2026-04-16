package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.dto.UserStatusRequest;
import com.gym.appointment.entity.User;
import com.gym.appointment.repository.UserRepository;
import com.gym.appointment.vo.UserView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserView> listUsers() {
        requireAdmin();
        return userRepository.findAll()
                .stream()
                .map(UserView::fromEntity)
                .toList();
    }

    public UserView updateStatus(Long id, UserStatusRequest request) {
        requireAdmin();
        User user = userRepository.findById(id).orElseThrow(() -> new BusinessException("User not found."));
        if ("admin".equals(user.getUsername()) && !request.getEnabled()) {
            throw new BusinessException("The default administrator account cannot be disabled.");
        }
        user.setEnabled(request.getEnabled());
        return UserView.fromEntity(userRepository.save(user));
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
