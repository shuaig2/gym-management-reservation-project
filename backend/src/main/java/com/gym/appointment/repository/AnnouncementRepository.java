package com.gym.appointment.repository;

import com.gym.appointment.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {

    List<Announcement> findAllByOrderByPublishTimeDesc();

    List<Announcement> findTop5ByOrderByPublishTimeDesc();
}
