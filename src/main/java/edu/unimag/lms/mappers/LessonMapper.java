package edu.unimag.lms.mappers;

import edu.unimag.lms.entities.Lesson;
import org.mapstruct.Mapper;
import edu.unimag.lms.dto.LessonDto.*;

@Mapper(componentModel = "spring", uses = {CourseMapper.class})
public interface LessonMapper {

    LessonResponse toResponse(Lesson lesson);

    LessonSummary toSummary(Lesson lesson);

}
