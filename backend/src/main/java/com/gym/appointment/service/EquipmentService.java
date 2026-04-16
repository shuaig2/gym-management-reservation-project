package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.dto.EquipmentRequest;
import com.gym.appointment.entity.Equipment;
import com.gym.appointment.repository.EquipmentRepository;
import com.gym.appointment.vo.EquipmentView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    public List<EquipmentView> listEquipment() {
        AuthContext.requireLogin();
        return equipmentRepository.findAllByOrderByCategoryAscNameAsc()
                .stream()
                .map(EquipmentView::fromEntity)
                .toList();
    }

    public EquipmentView createEquipment(EquipmentRequest request) {
        requireAdmin();
        validateRequest(request);
        Equipment equipment = new Equipment();
        applyRequest(equipment, request);
        return EquipmentView.fromEntity(equipmentRepository.save(equipment));
    }

    public EquipmentView updateEquipment(Long id, EquipmentRequest request) {
        requireAdmin();
        validateRequest(request);
        Equipment equipment = getEquipment(id);
        applyRequest(equipment, request);
        return EquipmentView.fromEntity(equipmentRepository.save(equipment));
    }

    public void deleteEquipment(Long id) {
        requireAdmin();
        Equipment equipment = getEquipment(id);
        equipmentRepository.delete(equipment);
    }

    public Equipment getEquipment(Long id) {
        return equipmentRepository.findById(id).orElseThrow(() -> new BusinessException("Equipment not found."));
    }

    private void applyRequest(Equipment equipment, EquipmentRequest request) {
        equipment.setName(request.getName());
        equipment.setCategory(request.getCategory());
        equipment.setDescription(request.getDescription());
        equipment.setImageUrl(request.getImageUrl());
        equipment.setLocation(request.getLocation());
        equipment.setAvailabilityWindow(request.getAvailabilityWindow());
        equipment.setQuantity(request.getQuantity());
        equipment.setStatus(request.getStatus() == null || request.getStatus().isBlank() ? "ACTIVE" : request.getStatus());
    }

    private void validateRequest(EquipmentRequest request) {
        if (request.getStatus() != null
                && !"ACTIVE".equals(request.getStatus())
                && !"INACTIVE".equals(request.getStatus())) {
            throw new BusinessException("Equipment status must be ACTIVE or INACTIVE.");
        }
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
