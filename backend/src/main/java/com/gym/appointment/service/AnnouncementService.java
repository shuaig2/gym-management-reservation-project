package com.gym.appointment.service;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.dto.AnnouncementRequest;
import com.gym.appointment.entity.Announcement;
import com.gym.appointment.repository.AnnouncementRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;

    public AnnouncementService(AnnouncementRepository announcementRepository) {
        this.announcementRepository = announcementRepository;
    }

    public List<Announcement> listAnnouncements() {
        return announcementRepository.findAllByOrderByPublishTimeDesc();
    }

    public Announcement createAnnouncement(AnnouncementRequest request) {
        requireAdmin();
        Announcement announcement = new Announcement();
        announcement.setTitle(request.getTitle());
        announcement.setContent(request.getContent());
        announcement.setPublishTime(LocalDateTime.now());
        return announcementRepository.save(announcement);
    }

    public ApiResponse<Void> deleteAnnouncement(Long id) {
        requireAdmin();
        if (!announcementRepository.existsById(id)) {
            throw new BusinessException("Announcement not found.");
        }
        announcementRepository.deleteById(id);
        return ApiResponse.success("Announcement deleted successfully.", null);
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
