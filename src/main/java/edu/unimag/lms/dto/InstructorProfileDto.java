package edu.unimag.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import edu.unimag.lms.dto.InstructorDto.*;

import java.io.Serializable;
import java.util.UUID;

public class InstructorProfileDto {

    public record InstructorProfileCreateRequest(@NotNull UUID instructorId, @NotBlank String phone, @NotBlank String bio)
            implements Serializable {}

    public record InstructorProfileUpdateRequest(String phone, String bio) implements Serializable{}

    public record InstructorProfileResponse(UUID id, String phone, String bio, InstructorSummary instructor)
            implements Serializable {}
}
