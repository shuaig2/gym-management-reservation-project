package com.gym.appointment.controller;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.dto.EquipmentReservationRequest;
import com.gym.appointment.service.EquipmentReservationService;
import com.gym.appointment.vo.EquipmentReservationView;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipment-reservations")
public class EquipmentReservationController {

    private final EquipmentReservationService equipmentReservationService;

    public EquipmentReservationController(EquipmentReservationService equipmentReservationService) {
        this.equipmentReservationService = equipmentReservationService;
    }

    @GetMapping("/mine")
    public ApiResponse<List<EquipmentReservationView>> listMyReservations() {
        return ApiResponse.success(equipmentReservationService.listMyReservations());
    }

    @GetMapping("/admin")
    public ApiResponse<List<EquipmentReservationView>> listAllReservations() {
        return ApiResponse.success(equipmentReservationService.listAllReservations());
    }

    @PostMapping
    public ApiResponse<EquipmentReservationView> createReservation(@Valid @RequestBody EquipmentReservationRequest request) {
        return ApiResponse.success("Equipment reserved successfully.", equipmentReservationService.createReservation(request));
    }

    @PutMapping("/{id}/cancel")
    public ApiResponse<Void> cancelReservation(@PathVariable Long id) {
        equipmentReservationService.cancelReservation(id);
        return ApiResponse.success("Equipment reservation cancelled successfully.", null);
    }
}
