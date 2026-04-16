package com.gym.appointment.controller;

import com.gym.appointment.common.ApiResponse;
import com.gym.appointment.dto.CourseRequest;
import com.gym.appointment.service.CourseService;
import com.gym.appointment.vo.CourseView;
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
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ApiResponse<List<CourseView>> listCourses() {
        return ApiResponse.success(courseService.listCourses());
    }

    @PostMapping
    public ApiResponse<CourseView> createCourse(@Valid @RequestBody CourseRequest request) {
        return ApiResponse.success("Course created successfully.", courseService.createCourse(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<CourseView> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequest request) {
        return ApiResponse.success("Course updated successfully.", courseService.updateCourse(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ApiResponse.success("Course deleted successfully.", null);
    }
}
