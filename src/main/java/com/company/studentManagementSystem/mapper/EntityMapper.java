package com.company.studentManagementSystem.mapper;

import com.company.studentManagementSystem.dto.AddressDto;
import com.company.studentManagementSystem.dto.CourseDto;
import com.company.studentManagementSystem.dto.CourseSummaryDto;
import com.company.studentManagementSystem.dto.StudentResponseDto;
import com.company.studentManagementSystem.entity.Address;
import com.company.studentManagementSystem.entity.Course;
import com.company.studentManagementSystem.entity.Student;

// Small shared helper so both StudentServiceImpl and CourseServiceImpl
// convert entities to DTOs the same way instead of duplicating the code.
public class EntityMapper {

    private EntityMapper() {
    }

    public static AddressDto toAddressDto(Address address) {
        AddressDto dto = new AddressDto();
        dto.setId(address.getId());
        dto.setType(address.getType());
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPincode(address.getPincode());
        return dto;
    }

    public static CourseSummaryDto toCourseSummaryDto(Course course) {
        CourseSummaryDto dto = new CourseSummaryDto();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setCourseType(course.getCourseType());
        return dto;
    }

    public static CourseDto toCourseDto(Course course) {
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setDescription(course.getDescription());
        dto.setCourseType(course.getCourseType());
        dto.setDuration(course.getDuration());
        dto.setCredits(course.getCredits());
        dto.setTopics(course.getTopics());
        return dto;
    }

    public static StudentResponseDto toStudentResponseDto(Student student) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setStudentCode(student.getStudentCode());
        dto.setName(student.getName());
        dto.setDateOfBirth(student.getDateOfBirth());
        dto.setGender(student.getGender());
        dto.setEmail(student.getEmail());
        dto.setMobileNumber(student.getMobileNumber());
        dto.setFatherName(student.getFatherName());
        dto.setMotherName(student.getMotherName());

        if (student.getAddresses() != null) {
            dto.setAddresses(student.getAddresses().stream()
                    .map(EntityMapper::toAddressDto)
                    .toList());
        }

        if (student.getCourses() != null) {
            dto.setCourses(student.getCourses().stream()
                    .map(EntityMapper::toCourseSummaryDto)
                    .toList());
        }

        return dto;
    }
}
