package edu.unimag.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import edu.unimag.lms.dto.CourseDto.CourseSummary;

import java.io.Serializable;
import java.util.UUID;

public class LessonDto {

    public record LessonCreateRequest(@NotNull UUID courseId, @NotBlank String title, int orderIndex)
            implements Serializable{}

    public record LessonUpdateRequest(String title, int orderIndex) implements Serializable{}

    public record LessonResponse(UUID id, String title, CourseSummary course, int orderIndex)
            implements Serializable{}

    public record LessonSummary(UUID id, String title, int orderIndex) implements Serializable {}

}
