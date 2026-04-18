package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.LessonDto.*;

import java.util.List;
import java.util.UUID;

public interface LessonService {

    LessonResponse createLesson(LessonCreateRequest req);
    LessonResponse updateLesson(UUID id, LessonUpdateRequest req);
    LessonResponse findById(UUID id);
    List<LessonResponse> findAll();

}
