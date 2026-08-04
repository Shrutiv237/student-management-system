package com.company.studentManagementSystem.service;

import com.company.studentManagementSystem.dto.CourseSummaryDto;
import com.company.studentManagementSystem.dto.StudentDto;
import com.company.studentManagementSystem.dto.StudentProfileUpdateDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;

import java.util.List;

public interface StudentService {

    StudentResponseDto addStudent(StudentDto dto);

    List<StudentResponseDto> searchByName(String name);

    StudentResponseDto getMyProfile(String studentCode);

    StudentResponseDto updateMyProfile(String studentCode, StudentProfileUpdateDto dto);

    List<CourseSummaryDto> getMyCourses(String studentCode, String keyword);

    void leaveCourse(String studentCode, Long courseId);
}
