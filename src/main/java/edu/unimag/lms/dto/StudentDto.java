package edu.unimag.lms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import edu.unimag.lms.dto.EnrollmentDto.EnrollmentSummary;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

public class StudentDto {
    public record StudentCreateRequest(@Email @NotBlank String email, @NotBlank String fullName) implements Serializable{}
    public record StudentUpdateRequest(String email) implements Serializable{}
    public record StudentResponse(UUID id, String email, String fullName, List<EnrollmentSummary> enrollments,
                                  int totalAssessments) implements Serializable{}
    public record StudentSummary(UUID id, String fullName) implements Serializable {}
}
