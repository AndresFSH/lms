package edu.unimag.lms.services.impl;

import edu.unimag.lms.dto.CourseDto.*;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.mappers.CourseMapper;
import edu.unimag.lms.repositories.CourseRepository;
import edu.unimag.lms.repositories.InstructorRepository;
import edu.unimag.lms.services.interfaces.CourseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepo;
    private final InstructorRepository instructorRepo;
    private final CourseMapper courseMapper;

    @Override
    @Transactional
    public CourseResponse createCourse(CourseCreateRequest req) {
        Instructor instructor = instructorRepo.findById(req.instructorId()).orElseThrow(()->
                new EntityNotFoundException("Instructor with id "+req.instructorId()+" not found"));
        Course course = Course.builder().instructor(instructor).title(req.title()).status(req.status())
                .active(req.active()).createdAt(Instant.now()).build();
        return courseMapper.toResponse(courseRepo.save(course));
    }

    @Override
    @Transactional
    public CourseResponse updateCourse(UUID id, CourseUpdateRequest req) {
        Course course = courseRepo.findById(id).orElseThrow(()->new  EntityNotFoundException("Course with id "
                +id+" not found"));
        course.setTitle(req.title());
        course.setStatus(req.status());
        course.setActive(req.active());
        course.setUpdatedAt(Instant.now());
        return courseMapper.toResponse(courseRepo.save(course));
    }

    @Override
    @Transactional
    public CourseResponse activateCourse(UUID id) {
        Course course = courseRepo.findById(id).orElseThrow(()->new  EntityNotFoundException("Course with id "
                +id+" not found"));
        course.setActive(true);
        return courseMapper.toResponse(courseRepo.save(course));
    }

    @Override
    @Transactional
    public CourseResponse deactivateCourse(UUID id) {
        Course course = courseRepo.findById(id).orElseThrow(()->new  EntityNotFoundException("Course with id "
                +id+" not found"));
        course.setActive(false);
        return courseMapper.toResponse(courseRepo.save(course));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse findById(UUID id) {
        return courseRepo.findById(id).map(courseMapper::toResponse).orElseThrow(()->
                new EntityNotFoundException("Course with id "+id+" not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> findAll() {
        return courseRepo.findAll().stream().map(courseMapper::toResponse).toList();
    }
}
