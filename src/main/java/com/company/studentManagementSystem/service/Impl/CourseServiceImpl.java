package com.company.studentManagementSystem.service.Impl;

import com.company.studentManagementSystem.dto.AssignCourseRequest;
import com.company.studentManagementSystem.dto.CourseDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;
import com.company.studentManagementSystem.entity.Course;
import com.company.studentManagementSystem.entity.Student;
import com.company.studentManagementSystem.exception.ResourceNotFoundException;
import com.company.studentManagementSystem.mapper.EntityMapper;
import com.company.studentManagementSystem.repository.CourseRepository;
import com.company.studentManagementSystem.repository.StudentRepository;
import com.company.studentManagementSystem.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional
    public CourseDto addCourse(CourseDto dto) {

        Course course = new Course();

        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        course.setCourseType(dto.getCourseType());
        course.setDuration(dto.getDuration());
        course.setCredits(dto.getCredits());
        course.setTopics(dto.getTopics() != null ? dto.getTopics() : new ArrayList<>());

        Course saved = courseRepository.save(course);
        return EntityMapper.toCourseDto(saved);
    }

    @Override
    public List<StudentResponseDto> getStudentsByCourse(Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        return course.getStudents()
                .stream()
                .map(EntityMapper::toStudentResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public StudentResponseDto assignCoursesToStudent(AssignCourseRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + request.getStudentId()));

        List<Course> courses = courseRepository.findAllById(request.getCourseIds());
        if (courses.size() != request.getCourseIds().size()) {
            throw new ResourceNotFoundException("One or more course IDs were not found");
        }

        student.getCourses().addAll(courses);

        Student saved = studentRepository.save(student);
        return EntityMapper.toStudentResponseDto(saved);
    }
}
