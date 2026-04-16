package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.common.LoginUser;
import com.gym.appointment.dto.EquipmentReservationRequest;
import com.gym.appointment.entity.Equipment;
import com.gym.appointment.entity.EquipmentReservation;
import com.gym.appointment.entity.User;
import com.gym.appointment.repository.EquipmentReservationRepository;
import com.gym.appointment.repository.UserRepository;
import com.gym.appointment.vo.EquipmentReservationView;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EquipmentReservationService {

    private final EquipmentReservationRepository equipmentReservationRepository;
    private final EquipmentService equipmentService;
    private final UserRepository userRepository;

    public EquipmentReservationService(EquipmentReservationRepository equipmentReservationRepository,
                                       EquipmentService equipmentService,
                                       UserRepository userRepository) {
        this.equipmentReservationRepository = equipmentReservationRepository;
        this.equipmentService = equipmentService;
        this.userRepository = userRepository;
    }

    @Transactional
    public EquipmentReservationView createReservation(EquipmentReservationRequest request) {
        LoginUser loginUser = AuthContext.requireLogin();
        validateRequest(request);
        Equipment equipment = equipmentService.getEquipment(request.getEquipmentId());
        if (!"ACTIVE".equals(equipment.getStatus())) {
            throw new BusinessException("This equipment is currently unavailable.");
        }
        long bookedSlots = equipmentReservationRepository.countOverlappingBookings(
                request.getEquipmentId(),
                request.getReservationDate(),
                request.getStartTime(),
                request.getEndTime()
        );
        if (bookedSlots >= equipment.getQuantity()) {
            throw new BusinessException("No slots are available for the selected time window.");
        }

        EquipmentReservation reservation = new EquipmentReservation();
        reservation.setUserId(loginUser.getUserId());
        reservation.setEquipmentId(request.getEquipmentId());
        reservation.setReservationDate(request.getReservationDate());
        reservation.setStartTime(request.getStartTime());
        reservation.setEndTime(request.getEndTime());
        reservation.setNotes(request.getNotes());
        reservation.setStatus("BOOKED");

        EquipmentReservation saved = equipmentReservationRepository.save(reservation);
        User user = userRepository.findById(loginUser.getUserId()).orElseThrow(() -> new BusinessException("User not found."));
        return EquipmentReservationView.from(saved, equipment, user);
    }

    @Transactional
    public void cancelReservation(Long reservationId) {
        LoginUser loginUser = AuthContext.requireLogin();
        EquipmentReservation reservation = equipmentReservationRepository.findById(reservationId)
                .orElseThrow(() -> new BusinessException("Equipment reservation not found."));
        if (!reservation.getUserId().equals(loginUser.getUserId()) && !loginUser.isAdmin()) {
            throw new BusinessException("You can only cancel your own equipment bookings.");
        }
        reservation.setStatus("CANCELLED");
        equipmentReservationRepository.save(reservation);
    }

    public List<EquipmentReservationView> listMyReservations() {
        LoginUser loginUser = AuthContext.requireLogin();
        User user = userRepository.findById(loginUser.getUserId()).orElseThrow(() -> new BusinessException("User not found."));
        return equipmentReservationRepository.findAllByUserIdOrderByReservationDateAscStartTimeAsc(loginUser.getUserId())
                .stream()
                .map(item -> EquipmentReservationView.from(item, equipmentService.getEquipment(item.getEquipmentId()), user))
                .toList();
    }

    public List<EquipmentReservationView> listAllReservations() {
        requireAdmin();
        return equipmentReservationRepository.findAllByOrderByReservationDateAscStartTimeAsc()
                .stream()
                .map(item -> {
                    User user = userRepository.findById(item.getUserId()).orElseThrow(() -> new BusinessException("User not found."));
                    Equipment equipment = equipmentService.getEquipment(item.getEquipmentId());
                    return EquipmentReservationView.from(item, equipment, user);
                })
                .toList();
    }

    private void validateRequest(EquipmentReservationRequest request) {
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BusinessException("End time must be later than start time.");
        }
        if (request.getReservationDate().isBefore(LocalDate.now())) {
            throw new BusinessException("Past dates cannot be reserved.");
        }
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
