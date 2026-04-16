package com.gym.appointment.vo;

import com.gym.appointment.entity.Equipment;
import com.gym.appointment.entity.EquipmentReservation;
import com.gym.appointment.entity.User;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class EquipmentReservationView {

    private Long id;
    private Long userId;
    private String username;
    private String realName;
    private Long equipmentId;
    private String equipmentName;
    private String category;
    private LocalDate reservationDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String location;
    private String notes;
    private String status;
    private LocalDateTime createTime;

    public static EquipmentReservationView from(EquipmentReservation reservation, Equipment equipment, User user) {
        EquipmentReservationView view = new EquipmentReservationView();
        view.setId(reservation.getId());
        view.setUserId(user.getId());
        view.setUsername(user.getUsername());
        view.setRealName(user.getRealName());
        view.setEquipmentId(equipment.getId());
        view.setEquipmentName(equipment.getName());
        view.setCategory(equipment.getCategory());
        view.setReservationDate(reservation.getReservationDate());
        view.setStartTime(reservation.getStartTime());
        view.setEndTime(reservation.getEndTime());
        view.setLocation(equipment.getLocation());
        view.setNotes(reservation.getNotes());
        view.setStatus(reservation.getStatus());
        view.setCreateTime(reservation.getCreateTime());
        return view;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public Long getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(Long equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}
