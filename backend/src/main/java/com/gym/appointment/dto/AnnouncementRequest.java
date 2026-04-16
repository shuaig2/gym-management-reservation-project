package com.gym.appointment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AnnouncementRequest {

    @NotBlank(message = "Announcement title is required.")
    @Size(max = 100, message = "Announcement title must be 100 characters or fewer.")
    private String title;

    @NotBlank(message = "Announcement content is required.")
    @Size(max = 2000, message = "Announcement content must be 2000 characters or fewer.")
    private String content;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
