package com.company.studentManagementSystem.dto;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class StudentProfileUpdateDto {

    @Email
    private String email;

    private String mobileNumber;
    private String fatherName;
    private String motherName;

    private List<AddressDto> addresses;
}
