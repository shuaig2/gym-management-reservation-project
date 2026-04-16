package com.gym.appointment.vo;

import com.gym.appointment.entity.Course;
import com.gym.appointment.entity.Reservation;
import com.gym.appointment.entity.User;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ReservationView {

    private Long id;
    private Long userId;
    private String username;
    private String realName;
    private Long courseId;
    private String courseName;
    private String coachName;
    private LocalDate courseDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String location;
    private String status;
    private LocalDateTime createTime;

    public static ReservationView from(Reservation reservation, Course course, User user) {
        ReservationView view = new ReservationView();
        view.setId(reservation.getId());
        view.setUserId(user.getId());
        view.setUsername(user.getUsername());
        view.setRealName(user.getRealName());
        view.setCourseId(course.getId());
        view.setCourseName(course.getName());
        view.setCoachName(course.getCoachName());
        view.setCourseDate(course.getCourseDate());
        view.setStartTime(course.getStartTime());
        view.setEndTime(course.getEndTime());
        view.setLocation(course.getLocation());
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

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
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

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}
