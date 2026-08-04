package com.company.studentManagementSystem.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AssignCourseRequest {

    @NotNull
    private Long studentId;

    @NotEmpty
    private List<Long> courseIds;
}
