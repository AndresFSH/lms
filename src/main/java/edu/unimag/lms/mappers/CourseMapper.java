package edu.unimag.lms.mappers;

import edu.unimag.lms.entities.Course;
import org.mapstruct.Mapper;
import edu.unimag.lms.dto.CourseDto.*;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {InstructorMapper.class})
public interface CourseMapper {

    @Mapping(target = "courseId", source = "id")
    @Mapping(target = "instructor", source = "instructor")
    @Mapping(target = "totalEnrollments", expression = "java(course.getEnrollments() != null ? " +
            "course.getEnrollments().size() : 0)")
    @Mapping(target = "lessons", source = "lessons")
    CourseResponse toResponse(Course course);

    CourseSummary toSummary(Course course);

}
