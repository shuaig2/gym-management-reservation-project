package com.gym.appointment.controller;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.dto.ReservationRequest;
import com.gym.appointment.service.ReservationService;
import com.gym.appointment.vo.ReservationView;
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
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/mine")
    public ApiResponse<List<ReservationView>> listMyReservations() {
        return ApiResponse.success(reservationService.listMyReservations());
    }

    @GetMapping("/admin")
    public ApiResponse<List<ReservationView>> listAllReservations() {
        return ApiResponse.success(reservationService.listAllReservations());
    }

    @PostMapping
    public ApiResponse<ReservationView> createReservation(@Valid @RequestBody ReservationRequest request) {
        return ApiResponse.success("Course booked successfully.", reservationService.createReservation(request.getCourseId()));
    }

    @PutMapping("/{id}/cancel")
    public ApiResponse<Void> cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return ApiResponse.success("Course booking cancelled successfully.", null);
    }
}
