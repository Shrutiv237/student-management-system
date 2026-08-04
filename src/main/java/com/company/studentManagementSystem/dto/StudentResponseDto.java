package com.company.studentManagementSystem.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class StudentResponseDto {
    private Long id;
    private String studentCode;
    private String name;
    private LocalDate dateOfBirth;
    private String gender;
    private String email;
    private String mobileNumber;
    private String fatherName;
    private String motherName;
    private List<AddressDto> addresses;
    private List<CourseSummaryDto> courses;
}
