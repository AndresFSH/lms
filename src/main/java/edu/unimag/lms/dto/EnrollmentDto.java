package edu.unimag.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import edu.unimag.lms.dto.CourseDto.CourseSummary;
import edu.unimag.lms.dto.StudentDto.StudentSummary;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public class EnrollmentDto {

    public record EnrollmentCreateRequest(@NotNull UUID studentId, @NotNull UUID courseId, @NotBlank String status)
            implements Serializable {}

    public record EnrollmentUpdateRequest(@NotBlank String status) implements Serializable {}
    public record EnrollmentResponse(UUID enrollmentId, StudentSummary student, CourseSummary course, String status,
                                     Instant enrolledAt) implements Serializable {}
    public record EnrollmentSummary(UUID enrollmentId, CourseSummary course, String status) implements Serializable{}
}
