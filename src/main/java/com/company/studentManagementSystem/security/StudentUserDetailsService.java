package com.company.studentManagementSystem.security;

import com.company.studentManagementSystem.entity.Student;
import com.company.studentManagementSystem.repository.StudentRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepository;

    public StudentUserDetailsService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String studentCode) throws UsernameNotFoundException {
        Student student = studentRepository.findByStudentCode(studentCode)
                .orElseThrow(() -> new UsernameNotFoundException("No student with code: " + studentCode));

        return new User(
                student.getStudentCode(),
                student.getDateOfBirth().toString(), // yyyy-MM-dd
                List.of(new SimpleGrantedAuthority("ROLE_STUDENT"))
        );
    }
}
