package com.company.studentManagementSystem.service.Impl;

import com.company.studentManagementSystem.dto.AddressDto;
import com.company.studentManagementSystem.dto.CourseSummaryDto;
import com.company.studentManagementSystem.dto.StudentDto;
import com.company.studentManagementSystem.dto.StudentProfileUpdateDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;
import com.company.studentManagementSystem.entity.Address;
import com.company.studentManagementSystem.entity.Course;
import com.company.studentManagementSystem.entity.Student;
import com.company.studentManagementSystem.exception.DuplicateStudentCodeException;
import com.company.studentManagementSystem.exception.ResourceNotFoundException;
import com.company.studentManagementSystem.mapper.EntityMapper;
import com.company.studentManagementSystem.repository.CourseRepository;
import com.company.studentManagementSystem.repository.StudentRepository;
import com.company.studentManagementSystem.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository,
                              CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public StudentResponseDto addStudent(StudentDto dto) {

        if (studentRepository.existsByStudentCode(dto.getStudentCode())) {
            throw new DuplicateStudentCodeException(
                    "A student with code '" + dto.getStudentCode() + "' already exists");
        }

        Student student = new Student();

        student.setStudentCode(dto.getStudentCode());
        student.setName(dto.getName());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setGender(dto.getGender());
        student.setEmail(dto.getEmail());
        student.setMobileNumber(dto.getMobileNumber());
        student.setFatherName(dto.getFatherName());
        student.setMotherName(dto.getMotherName());

        // Map addresses
        if (dto.getAddresses() != null) {

            List<Address> addresses = dto.getAddresses()
                    .stream()
                    .map(a -> {
                        Address address = new Address();
                        address.setType(a.getType());
                        address.setStreet(a.getStreet());
                        address.setCity(a.getCity());
                        address.setState(a.getState());
                        address.setPincode(a.getPincode());
                        address.setStudent(student);
                        return address;
                    }).toList();

            student.setAddresses(addresses);
        } else {
            student.setAddresses(new ArrayList<>());
        }

        Student saved = studentRepository.save(student);

        return EntityMapper.toStudentResponseDto(saved);
    }

    @Override
    public List<StudentResponseDto> searchByName(String name) {

        return studentRepository.findByName(name)
                .stream()
                .map(EntityMapper::toStudentResponseDto)
                .toList();
    }

    @Override
    public StudentResponseDto getMyProfile(String studentCode) {
        Student student = getStudentOrThrow(studentCode);
        return EntityMapper.toStudentResponseDto(student);
    }

    @Override
    @Transactional
    public StudentResponseDto updateMyProfile(String studentCode, StudentProfileUpdateDto dto) {
        Student student = getStudentOrThrow(studentCode);

        if (dto.getEmail() != null) {
            student.setEmail(dto.getEmail());
        }
        if (dto.getMobileNumber() != null) {
            student.setMobileNumber(dto.getMobileNumber());
        }
        if (dto.getFatherName() != null) {
            student.setFatherName(dto.getFatherName());
        }
        if (dto.getMotherName() != null) {
            student.setMotherName(dto.getMotherName());
        }
        if (dto.getAddresses() != null) {
            student.getAddresses().clear();
            for (AddressDto a : dto.getAddresses()) {
                Address address = new Address();
                address.setType(a.getType());
                address.setStreet(a.getStreet());
                address.setCity(a.getCity());
                address.setState(a.getState());
                address.setPincode(a.getPincode());
                address.setStudent(student);
                student.getAddresses().add(address);
            }
        }

        Student saved = studentRepository.save(student);
        return EntityMapper.toStudentResponseDto(saved);
    }

    @Override
    public List<CourseSummaryDto> getMyCourses(String studentCode, String keyword) {
        Student student = getStudentOrThrow(studentCode);

        return student.getCourses().stream()
                .filter(c -> matchesKeyword(c, keyword))
                .map(EntityMapper::toCourseSummaryDto)
                .toList();
    }

    private boolean matchesKeyword(Course course, String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return true;
        }
        String lower = keyword.toLowerCase();
        boolean nameMatches = course.getCourseName() != null
                && course.getCourseName().toLowerCase().contains(lower);
        boolean topicMatches = course.getTopics() != null
                && course.getTopics().stream().anyMatch(t -> t.toLowerCase().contains(lower));
        return nameMatches || topicMatches;
    }

    @Override
    @Transactional
    public void leaveCourse(String studentCode, Long courseId) {
        Student student = getStudentOrThrow(studentCode);

        boolean removed = student.getCourses().removeIf(c -> c.getId().equals(courseId));
        if (!removed) {
            throw new ResourceNotFoundException(
                    "You are not enrolled in course id: " + courseId);
        }
        studentRepository.save(student);
    }

    private Student getStudentOrThrow(String studentCode) {
        return studentRepository.findByStudentCode(studentCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with code: " + studentCode));
    }
}
