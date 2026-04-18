package edu.unimag.lms.mappers;

import edu.unimag.lms.entities.Student;
import org.mapstruct.Mapper;
import edu.unimag.lms.dto.StudentDto.*;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {EnrollmentMapper.class})
public interface StudentMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "enrollments", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "assessments", ignore = true)
    Student toEntity(StudentCreateRequest req);

    @Mapping(target = "totalAssessments", expression = "java(student.getAssessments()!=null ?" +
            "student.getAssessments().size() : 0)")
    StudentResponse toResponse(Student student);

    StudentSummary toSummary(Student student);
}
