package com.gym.appointment.vo;

import com.gym.appointment.entity.Equipment;

import java.time.LocalDateTime;

public class EquipmentView {

    private Long id;
    private String name;
    private String category;
    private String description;
    private String imageUrl;
    private String location;
    private String availabilityWindow;
    private Integer quantity;
    private String status;
    private LocalDateTime createTime;

    public static EquipmentView fromEntity(Equipment equipment) {
        EquipmentView view = new EquipmentView();
        view.setId(equipment.getId());
        view.setName(equipment.getName());
        view.setCategory(equipment.getCategory());
        view.setDescription(equipment.getDescription());
        view.setImageUrl(equipment.getImageUrl());
        view.setLocation(equipment.getLocation());
        view.setAvailabilityWindow(equipment.getAvailabilityWindow());
        view.setQuantity(equipment.getQuantity());
        view.setStatus(equipment.getStatus());
        view.setCreateTime(equipment.getCreateTime());
        return view;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAvailabilityWindow() {
        return availabilityWindow;
    }

    public void setAvailabilityWindow(String availabilityWindow) {
        this.availabilityWindow = availabilityWindow;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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
