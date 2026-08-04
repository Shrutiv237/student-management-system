package com.company.studentManagementSystem.exception;

public class DuplicateStudentCodeException extends RuntimeException {
    public DuplicateStudentCodeException(String message) {
        super(message);
    }
}
