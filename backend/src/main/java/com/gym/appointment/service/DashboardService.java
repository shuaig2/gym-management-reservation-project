package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.entity.Announcement;
import com.gym.appointment.repository.AnnouncementRepository;
import com.gym.appointment.repository.CourseRepository;
import com.gym.appointment.repository.EquipmentRepository;
import com.gym.appointment.repository.EquipmentReservationRepository;
import com.gym.appointment.repository.ReservationRepository;
import com.gym.appointment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final ReservationRepository reservationRepository;
    private final AnnouncementRepository announcementRepository;
    private final EquipmentRepository equipmentRepository;
    private final EquipmentReservationRepository equipmentReservationRepository;

    public DashboardService(UserRepository userRepository,
                            CourseRepository courseRepository,
                            ReservationRepository reservationRepository,
                            AnnouncementRepository announcementRepository,
                            EquipmentRepository equipmentRepository,
                            EquipmentReservationRepository equipmentReservationRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.reservationRepository = reservationRepository;
        this.announcementRepository = announcementRepository;
        this.equipmentRepository = equipmentRepository;
        this.equipmentReservationRepository = equipmentReservationRepository;
    }

    public Map<String, Object> adminOverview() {
        requireAdmin();
        Map<String, Object> data = new HashMap<>();
        data.put("totalUsers", userRepository.countByRole("USER"));
        data.put("totalCourses", courseRepository.count());
        data.put("totalReservations", reservationRepository.countByStatus("BOOKED"));
        data.put("todayCourses", courseRepository.countByCourseDate(LocalDate.now()));
        data.put("totalEquipments", equipmentRepository.count());
        data.put("totalEquipmentReservations", equipmentReservationRepository.countByStatus("BOOKED"));
        data.put("latestAnnouncements", announcementRepository.findTop5ByOrderByPublishTimeDesc()
                .stream()
                .map(Announcement::getTitle)
                .toList());
        return data;
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
