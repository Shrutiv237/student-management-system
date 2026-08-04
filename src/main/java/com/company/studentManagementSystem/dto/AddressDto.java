package com.company.studentManagementSystem.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressDto {
    private Long id;
    private String type;
    private String street;
    private String city;
    private String state;
    private String pincode;
}
