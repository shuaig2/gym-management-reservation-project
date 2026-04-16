package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.common.LoginUser;
import com.gym.appointment.entity.Course;
import com.gym.appointment.entity.Reservation;
import com.gym.appointment.entity.User;
import com.gym.appointment.repository.ReservationRepository;
import com.gym.appointment.repository.UserRepository;
import com.gym.appointment.vo.ReservationView;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final CourseService courseService;
    private final UserRepository userRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              CourseService courseService,
                              UserRepository userRepository) {
        this.reservationRepository = reservationRepository;
        this.courseService = courseService;
        this.userRepository = userRepository;
    }

    @Transactional
    public ReservationView createReservation(Long courseId) {
        LoginUser loginUser = AuthContext.requireLogin();
        Course course = courseService.getCourse(courseId);
        if (!"OPEN".equals(course.getStatus())) {
            throw new BusinessException("This course is not available for booking.");
        }
        if (course.getCourseDate().isBefore(LocalDate.now())) {
            throw new BusinessException("Past courses cannot be booked.");
        }
        long bookedCount = reservationRepository.countByCourseIdAndStatus(courseId, "BOOKED");
        if (bookedCount >= course.getCapacity()) {
            throw new BusinessException("This course is fully booked.");
        }

        Reservation reservation = reservationRepository.findByUserIdAndCourseId(loginUser.getUserId(), courseId)
                .orElseGet(Reservation::new);
        if ("BOOKED".equals(reservation.getStatus())) {
            throw new BusinessException("You have already booked this course.");
        }
        reservation.setUserId(loginUser.getUserId());
        reservation.setCourseId(courseId);
        reservation.setStatus("BOOKED");
        reservation.setCreateTime(LocalDateTime.now());

        Reservation saved = reservationRepository.save(reservation);
        User user = userRepository.findById(loginUser.getUserId()).orElseThrow(() -> new BusinessException("User not found."));
        return ReservationView.from(saved, course, user);
    }

    @Transactional
    public void cancelReservation(Long reservationId) {
        LoginUser loginUser = AuthContext.requireLogin();
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new BusinessException("Reservation not found."));
        if (!reservation.getUserId().equals(loginUser.getUserId()) && !loginUser.isAdmin()) {
            throw new BusinessException("You can only cancel your own bookings.");
        }
        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);
    }

    public List<ReservationView> listMyReservations() {
        LoginUser loginUser = AuthContext.requireLogin();
        User user = userRepository.findById(loginUser.getUserId()).orElseThrow(() -> new BusinessException("User not found."));
        return reservationRepository.findAllByUserIdOrderByCreateTimeDesc(loginUser.getUserId())
                .stream()
                .map(item -> ReservationView.from(item, courseService.getCourse(item.getCourseId()), user))
                .toList();
    }

    public List<ReservationView> listAllReservations() {
        requireAdmin();
        return reservationRepository.findAllByOrderByCreateTimeDesc()
                .stream()
                .map(item -> {
                    User user = userRepository.findById(item.getUserId()).orElseThrow(() -> new BusinessException("User not found."));
                    Course course = courseService.getCourse(item.getCourseId());
                    return ReservationView.from(item, course, user);
                })
                .toList();
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
