package com.gym.appointment.repository;

import com.gym.appointment.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Optional<Reservation> findByUserIdAndCourseId(Long userId, Long courseId);

    List<Reservation> findAllByUserIdOrderByCreateTimeDesc(Long userId);

    List<Reservation> findAllByOrderByCreateTimeDesc();

    long countByCourseIdAndStatus(Long courseId, String status);

    long countByStatus(String status);
}
