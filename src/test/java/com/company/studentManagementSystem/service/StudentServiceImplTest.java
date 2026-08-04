package com.company.studentManagementSystem.service;

import com.company.studentManagementSystem.dto.StudentDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;
import com.company.studentManagementSystem.entity.Student;
import com.company.studentManagementSystem.exception.DuplicateStudentCodeException;
import com.company.studentManagementSystem.exception.ResourceNotFoundException;
import com.company.studentManagementSystem.repository.CourseRepository;
import com.company.studentManagementSystem.repository.StudentRepository;
import com.company.studentManagementSystem.service.Impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    private StudentServiceImpl studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentServiceImpl(studentRepository, courseRepository);
    }

    @Test
    void addStudent_savesStudent_whenStudentCodeIsUnique() {
        StudentDto dto = new StudentDto();
        dto.setStudentCode("STU1");
        dto.setName("Shruti");
        dto.setDateOfBirth(LocalDate.of(1999, 7, 15));
        dto.setGender("FEMALE");

        when(studentRepository.existsByStudentCode("STU1")).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> {
            Student s = invocation.getArgument(0);
            s.setId(1L);
            return s;
        });

        StudentResponseDto result = studentService.addStudent(dto);

        assertEquals("Shruti", result.getName());
        assertEquals("STU1", result.getStudentCode());
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void addStudent_throwsException_whenStudentCodeAlreadyExists() {
        StudentDto dto = new StudentDto();
        dto.setStudentCode("STU1");
        dto.setName("Shruti");
        dto.setDateOfBirth(LocalDate.of(1999, 7, 15));

        when(studentRepository.existsByStudentCode("STU1")).thenReturn(true);

        assertThrows(DuplicateStudentCodeException.class, () -> studentService.addStudent(dto));
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void getMyProfile_throwsException_whenStudentCodeNotFound() {
        when(studentRepository.findByStudentCode("UNKNOWN")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> studentService.getMyProfile("UNKNOWN"));
    }
}
