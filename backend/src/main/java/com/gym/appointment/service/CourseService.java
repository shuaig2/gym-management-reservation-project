package com.gym.appointment.service;

import com.gym.appointment.common.AuthContext;
import com.gym.appointment.common.BusinessException;
import com.gym.appointment.common.LoginUser;
import com.gym.appointment.dto.CourseRequest;
import com.gym.appointment.entity.Course;
import com.gym.appointment.entity.Reservation;
import com.gym.appointment.repository.CourseRepository;
import com.gym.appointment.repository.ReservationRepository;
import com.gym.appointment.vo.CourseView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final ReservationRepository reservationRepository;

    public CourseService(CourseRepository courseRepository, ReservationRepository reservationRepository) {
        this.courseRepository = courseRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<CourseView> listCourses() {
        LoginUser loginUser = AuthContext.requireLogin();
        return courseRepository.findAllByOrderByCourseDateAscStartTimeAsc()
                .stream()
                .map(course -> toView(course, loginUser.getUserId()))
                .toList();
    }

    public CourseView createCourse(CourseRequest request) {
        requireAdmin();
        validateCourseRequest(request);
        Course course = new Course();
        applyRequest(course, request);
        return toView(courseRepository.save(course), null);
    }

    public CourseView updateCourse(Long id, CourseRequest request) {
        requireAdmin();
        validateCourseRequest(request);
        Course course = courseRepository.findById(id).orElseThrow(() -> new BusinessException("Course not found."));
        applyRequest(course, request);
        return toView(courseRepository.save(course), null);
    }

    public void deleteCourse(Long id) {
        requireAdmin();
        Course course = courseRepository.findById(id).orElseThrow(() -> new BusinessException("Course not found."));
        long reservedCount = reservationRepository.countByCourseIdAndStatus(course.getId(), "BOOKED");
        if (reservedCount > 0) {
            throw new BusinessException("This course already has active bookings and cannot be deleted.");
        }
        courseRepository.delete(course);
    }

    public Course getCourse(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new BusinessException("Course not found."));
    }

    public CourseView toView(Course course, Long currentUserId) {
        long reservedCount = reservationRepository.countByCourseIdAndStatus(course.getId(), "BOOKED");
        boolean reserved = false;
        if (currentUserId != null) {
            reserved = reservationRepository.findByUserIdAndCourseId(currentUserId, course.getId())
                    .map(Reservation::getStatus)
                    .filter("BOOKED"::equals)
                    .isPresent();
        }
        return CourseView.from(course, reservedCount, reserved);
    }

    private void applyRequest(Course course, CourseRequest request) {
        course.setName(request.getName());
        course.setCoachName(request.getCoachName());
        course.setDescription(request.getDescription());
        course.setCourseDate(request.getCourseDate());
        course.setStartTime(request.getStartTime());
        course.setEndTime(request.getEndTime());
        course.setCapacity(request.getCapacity());
        course.setLocation(request.getLocation());
        course.setStatus(request.getStatus() == null || request.getStatus().isBlank() ? "OPEN" : request.getStatus());
    }

    private void validateCourseRequest(CourseRequest request) {
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BusinessException("End time must be later than start time.");
        }
        if (request.getStatus() != null
                && !"OPEN".equals(request.getStatus())
                && !"CLOSED".equals(request.getStatus())) {
            throw new BusinessException("Course status must be OPEN or CLOSED.");
        }
    }

    private void requireAdmin() {
        if (!AuthContext.requireLogin().isAdmin()) {
            throw new BusinessException("Administrator access is required.");
        }
    }
}
