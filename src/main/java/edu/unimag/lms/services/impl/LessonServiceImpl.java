package edu.unimag.lms.services.impl;

import edu.unimag.lms.dto.LessonDto.*;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Lesson;
import edu.unimag.lms.mappers.LessonMapper;
import edu.unimag.lms.repositories.CourseRepository;
import edu.unimag.lms.repositories.LessonRepository;
import edu.unimag.lms.services.interfaces.LessonService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepo;
    private final CourseRepository courseRepo;
    private final LessonMapper lessonMapper;

    @Override
    @Transactional
    public LessonResponse createLesson(LessonCreateRequest req) {
        Course course = courseRepo.findById(req.courseId()).orElseThrow(()->
                new EntityNotFoundException("Course with id: "+req.courseId()+" not found"));
        Lesson lesson = Lesson.builder().course(course).title(req.title()).orderIndex(req.orderIndex()).build();
        return lessonMapper.toResponse(lessonRepo.save(lesson));
    }

    @Override
    @Transactional
    public LessonResponse updateLesson(UUID id, LessonUpdateRequest req) {
        Lesson lesson = lessonRepo.findById(id).orElseThrow(()->
                new EntityNotFoundException("Lesson with id: "+id+" not found"));
        lesson.setTitle(req.title());
        lesson.setOrderIndex(req.orderIndex());
        return lessonMapper.toResponse(lessonRepo.save(lesson));
    }

    @Override
    @Transactional(readOnly = true)
    public LessonResponse findById(UUID id) {
        return lessonRepo.findById(id).map(lessonMapper::toResponse).orElseThrow(()->
                new EntityNotFoundException("Lesson with id: "+id+" not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonResponse> findAll() {
        return lessonRepo.findAll().stream().map(lessonMapper::toResponse).toList();
    }
}
