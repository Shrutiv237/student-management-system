package com.company.studentManagementSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class StudentDto {

    @NotBlank
    private String studentCode;

    @NotBlank
    private String name;

    @NotNull
    private LocalDate dateOfBirth;

    private String gender;

    @Email
    private String email;

    private String mobileNumber;

    private String fatherName;
    private String motherName;

    private List<AddressDto> addresses;
}
