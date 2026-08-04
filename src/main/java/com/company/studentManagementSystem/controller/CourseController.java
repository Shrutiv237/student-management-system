package com.company.studentManagementSystem.controller;

import com.company.studentManagementSystem.dto.AssignCourseRequest;
import com.company.studentManagementSystem.dto.CourseDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;
import com.company.studentManagementSystem.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseDto addCourse(@Valid @RequestBody CourseDto dto) {
        return courseService.addCourse(dto);
    }

    @GetMapping("/{courseId}/students")
    public List<StudentResponseDto> getStudents(@PathVariable Long courseId) {
        return courseService.getStudentsByCourse(courseId);
    }

    @PostMapping("/assign")
    public StudentResponseDto assignCourses(@Valid @RequestBody AssignCourseRequest request) {
        return courseService.assignCoursesToStudent(request);
    }
}
