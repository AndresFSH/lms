package edu.unimag.lms.mappers;

import edu.unimag.lms.entities.Enrollment;
import org.mapstruct.Mapper;
import edu.unimag.lms.dto.EnrollmentDto.*;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CourseMapper.class, StudentMapper.class})
public interface EnrollmentMapper {

        @Mapping(target = "enrollmentId", source = "id")
        EnrollmentResponse toResponse(Enrollment enrollment);

        @Mapping(target = "enrollmentId", source = "id")
        EnrollmentSummary toSummary(Enrollment enrollment);

}
