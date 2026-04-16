package com.gym.appointment.controller;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.dto.AnnouncementRequest;
import com.gym.appointment.entity.Announcement;
import com.gym.appointment.service.AnnouncementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/announcements")
public class AnnouncementController {

    private final AnnouncementService announcementService;

    public AnnouncementController(AnnouncementService announcementService) {
        this.announcementService = announcementService;
    }

    @GetMapping
    public ApiResponse<List<Announcement>> listAnnouncements() {
        return ApiResponse.success(announcementService.listAnnouncements());
    }

    @PostMapping
    public ApiResponse<Announcement> createAnnouncement(@Valid @RequestBody AnnouncementRequest request) {
        return ApiResponse.success("Announcement published successfully.", announcementService.createAnnouncement(request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAnnouncement(@PathVariable Long id) {
        return announcementService.deleteAnnouncement(id);
    }
}
