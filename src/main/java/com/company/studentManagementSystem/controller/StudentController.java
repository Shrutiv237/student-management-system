package com.company.studentManagementSystem.controller;

import com.company.studentManagementSystem.dto.CourseSummaryDto;
import com.company.studentManagementSystem.dto.StudentDto;
import com.company.studentManagementSystem.dto.StudentProfileUpdateDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;
import com.company.studentManagementSystem.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping
    public StudentResponseDto addStudent(@Valid @RequestBody StudentDto dto) {
        return studentService.addStudent(dto);
    }

    @GetMapping("/search")
    public List<StudentResponseDto> search(@RequestParam String name) {
        return studentService.searchByName(name);
    }


    @GetMapping("/me")
    public StudentResponseDto getMyProfile(Authentication authentication) {
        return studentService.getMyProfile(authentication.getName());
    }

    @PutMapping("/me")
    public StudentResponseDto updateMyProfile(Authentication authentication,
                                               @Valid @RequestBody StudentProfileUpdateDto dto) {
        return studentService.updateMyProfile(authentication.getName(), dto);
    }

    @GetMapping("/me/courses")
    public List<CourseSummaryDto> getMyCourses(Authentication authentication,
                                                @RequestParam(required = false) String keyword) {
        return studentService.getMyCourses(authentication.getName(), keyword);
    }

    @DeleteMapping("/me/courses/{courseId}")
    public void leaveCourse(Authentication authentication, @PathVariable Long courseId) {
        studentService.leaveCourse(authentication.getName(), courseId);
    }
}
