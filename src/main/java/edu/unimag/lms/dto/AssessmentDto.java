package edu.unimag.lms.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import edu.unimag.lms.dto.CourseDto.CourseSummary;
import edu.unimag.lms.dto.StudentDto.StudentSummary;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public class AssessmentDto {
    public record AssessmentCreateRequest(@NotNull UUID studentId, @NotNull UUID courseId,
                                          @NotBlank String type, @Min(0) @Max(100) int score, @NotNull Instant takenAt)
            implements Serializable{}

    public record AssessmentUpdateRequest(int score) implements Serializable{}

    public record AssessmentResponse(UUID id, StudentSummary student, CourseSummary course, String type, int score,
                                     Instant takenAt) implements Serializable{}
}
