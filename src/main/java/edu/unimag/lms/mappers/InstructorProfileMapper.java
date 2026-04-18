package edu.unimag.lms.mappers;

import edu.unimag.lms.dto.InstructorProfileDto.*;
import edu.unimag.lms.entities.InstructorProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {InstructorMapper.class})
public interface InstructorProfileMapper {

    InstructorProfileResponse toResponse(InstructorProfile instructorProfile);

}
