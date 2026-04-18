package edu.unimag.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import edu.unimag.lms.dto.LessonDto.LessonSummary;
import edu.unimag.lms.dto.InstructorDto.InstructorSummary;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class CourseDto {

    public record CourseCreateRequest(@NotNull UUID instructorId, @NotBlank String title, @NotBlank String status,
                                      boolean active) implements Serializable {}

    public record CourseUpdateRequest(@NotBlank String title, @NotBlank String status, boolean active)
            implements Serializable{}

    public record CourseResponse(UUID courseId, InstructorSummary instructor, String title, String status,
                                 boolean active, int totalEnrollments, List<LessonSummary> lessons, Instant createdAt)
            implements Serializable{}

    public record CourseSummary(UUID id, String title, String status) implements Serializable {}
}
