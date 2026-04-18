package edu.unimag.lms.mappers;

import edu.unimag.lms.entities.Assessment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import edu.unimag.lms.dto.AssessmentDto.*;

@Mapper(componentModel = "spring", uses = {CourseMapper.class, StudentMapper.class})
public interface AssessmentMapper {

    AssessmentResponse toResponse(Assessment assessment);

}
