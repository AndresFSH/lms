package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.CourseDto.*;

import java.util.List;
import java.util.UUID;

public interface CourseService {

    CourseResponse createCourse(CourseCreateRequest req);
    CourseResponse updateCourse(UUID id, CourseUpdateRequest req);
    CourseResponse activateCourse(UUID id);
    CourseResponse deactivateCourse(UUID id);
    CourseResponse findById(UUID id);
    List<CourseResponse> findAll();

}
