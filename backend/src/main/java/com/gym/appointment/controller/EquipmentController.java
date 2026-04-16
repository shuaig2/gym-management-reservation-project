package com.gym.appointment.controller;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.dto.EquipmentRequest;
import com.gym.appointment.service.EquipmentService;
import com.gym.appointment.vo.EquipmentView;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping
    public ApiResponse<List<EquipmentView>> listEquipment() {
        return ApiResponse.success(equipmentService.listEquipment());
    }

    @PostMapping
    public ApiResponse<EquipmentView> createEquipment(@Valid @RequestBody EquipmentRequest request) {
        return ApiResponse.success("Equipment created successfully.", equipmentService.createEquipment(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<EquipmentView> updateEquipment(@PathVariable Long id, @Valid @RequestBody EquipmentRequest request) {
        return ApiResponse.success("Equipment updated successfully.", equipmentService.updateEquipment(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteEquipment(id);
        return ApiResponse.success("Equipment deleted successfully.", null);
    }
}
