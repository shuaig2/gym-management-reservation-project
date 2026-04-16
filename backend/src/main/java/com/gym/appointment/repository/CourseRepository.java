package com.gym.appointment.repository;

import com.gym.appointment.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findAllByOrderByCourseDateAscStartTimeAsc();

    long countByCourseDate(LocalDate courseDate);
}
