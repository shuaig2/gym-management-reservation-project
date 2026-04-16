package com.gym.appointment.repository;

import com.gym.appointment.entity.EquipmentReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface EquipmentReservationRepository extends JpaRepository<EquipmentReservation, Long> {

    List<EquipmentReservation> findAllByUserIdOrderByReservationDateAscStartTimeAsc(Long userId);

    List<EquipmentReservation> findAllByOrderByReservationDateAscStartTimeAsc();

    long countByStatus(String status);

    @Query("""
            select count(er) from EquipmentReservation er
            where er.equipmentId = :equipmentId
              and er.reservationDate = :reservationDate
              and er.status = 'BOOKED'
              and er.startTime < :endTime
              and er.endTime > :startTime
            """)
    long countOverlappingBookings(@Param("equipmentId") Long equipmentId,
                                  @Param("reservationDate") LocalDate reservationDate,
                                  @Param("startTime") LocalTime startTime,
                                  @Param("endTime") LocalTime endTime);
}
