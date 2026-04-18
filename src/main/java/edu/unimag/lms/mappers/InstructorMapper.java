package edu.unimag.lms.mappers;

import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.InstructorProfile;
import org.mapstruct.Mapper;
import edu.unimag.lms.dto.InstructorDto.*;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InstructorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "courses", ignore = true)
    @Mapping(target = "instructorProfile", ignore = true)
    Instructor toEntity(InstructorCreateRequest req);

    @Mapping(target = "totalCourses", expression = "java(instructor.getCourses() != null ? " +
            "instructor.getCourses().size() : 0)")
    InstructorResponse toResponse(Instructor instructor);

    InstructorSummary toSummary(Instructor instructor);

}
