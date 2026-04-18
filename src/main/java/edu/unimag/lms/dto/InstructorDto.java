package edu.unimag.lms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;
import java.util.UUID;

public class InstructorDto {

    public record InstructorCreateRequest(@Email @NotBlank String email, String fullName)
            implements Serializable {}

    public record InstructorUpdateRequest(String email) implements Serializable {}

    public record InstructorResponse(UUID id, String email, String fullName, int totalCourses)
            implements Serializable {}

    public record InstructorSummary(UUID id,String fullName, String email) implements Serializable {}
}
