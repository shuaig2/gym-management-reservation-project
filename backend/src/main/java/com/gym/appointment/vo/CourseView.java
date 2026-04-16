package com.gym.appointment.vo;

import com.gym.appointment.entity.Course;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class CourseView {

    private Long id;
    private String name;
    private String coachName;
    private String description;
    private LocalDate courseDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer capacity;
    private String location;
    private String status;
    private Long reservedCount;
    private Boolean reserved;
    private LocalDateTime createTime;

    public static CourseView from(Course course, long reservedCount, boolean reserved) {
        CourseView view = new CourseView();
        view.setId(course.getId());
        view.setName(course.getName());
        view.setCoachName(course.getCoachName());
        view.setDescription(course.getDescription());
        view.setCourseDate(course.getCourseDate());
        view.setStartTime(course.getStartTime());
        view.setEndTime(course.getEndTime());
        view.setCapacity(course.getCapacity());
        view.setLocation(course.getLocation());
        view.setStatus(course.getStatus());
        view.setReservedCount(reservedCount);
        view.setReserved(reserved);
        view.setCreateTime(course.getCreateTime());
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

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCourseDate() {
        return courseDate;
    }

    public void setCourseDate(LocalDate courseDate) {
        this.courseDate = courseDate;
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

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getReservedCount() {
        return reservedCount;
    }

    public void setReservedCount(Long reservedCount) {
        this.reservedCount = reservedCount;
    }

    public Boolean getReserved() {
        return reserved;
    }

    public void setReserved(Boolean reserved) {
        this.reserved = reserved;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}
