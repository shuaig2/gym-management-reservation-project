package com.gym.appointment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EquipmentRequest {

    @NotBlank(message = "Equipment name is required.")
    @Size(max = 100, message = "Equipment name must be 100 characters or fewer.")
    private String name;

    @NotBlank(message = "Category is required.")
    @Size(max = 50, message = "Category must be 50 characters or fewer.")
    private String category;

    @Size(max = 500, message = "Description must be 500 characters or fewer.")
    private String description;

    @Size(max = 255, message = "Image URL must be 255 characters or fewer.")
    private String imageUrl;

    @NotBlank(message = "Location is required.")
    @Size(max = 100, message = "Location must be 100 characters or fewer.")
    private String location;

    @NotBlank(message = "Availability window is required.")
    @Size(max = 50, message = "Availability window must be 50 characters or fewer.")
    private String availabilityWindow;

    @NotNull(message = "Quantity is required.")
    @Min(value = 1, message = "Quantity must be at least 1.")
    private Integer quantity;

    private String status;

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
}
