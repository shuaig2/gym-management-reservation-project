package com.gym.appointment.repository;

import com.gym.appointment.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    List<Equipment> findAllByOrderByCategoryAscNameAsc();

    long countByStatus(String status);
}
