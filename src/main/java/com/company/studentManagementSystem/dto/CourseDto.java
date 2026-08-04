package com.company.studentManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CourseDto {

    private Long id;

    @NotBlank
    private String courseName;

    private String description;
    private String courseType;
    private Integer duration;
    private Integer credits;
    private List<String> topics;
}
