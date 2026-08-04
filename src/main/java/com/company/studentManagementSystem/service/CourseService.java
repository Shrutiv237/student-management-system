package com.company.studentManagementSystem.service;

import com.company.studentManagementSystem.dto.AssignCourseRequest;
import com.company.studentManagementSystem.dto.CourseDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;

import java.util.List;

public interface CourseService {
    CourseDto addCourse(CourseDto dto);

    List<StudentResponseDto> getStudentsByCourse(Long courseId);

    StudentResponseDto assignCoursesToStudent(AssignCourseRequest request);
}
