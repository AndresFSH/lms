package edu.unimag.lms.services.impl;

import edu.unimag.lms.dto.AssessmentDto.*;
import edu.unimag.lms.entities.Assessment;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.mappers.AssessmentMapper;
import edu.unimag.lms.repositories.AssessmentRepository;
import edu.unimag.lms.repositories.CourseRepository;
import edu.unimag.lms.repositories.StudentRepository;
import edu.unimag.lms.services.interfaces.AssessmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssessmentServiceImpl implements AssessmentService {

    private final AssessmentRepository assessmentRepo;
    private final CourseRepository courseRepo;
    private final StudentRepository studentRepo;
    private final AssessmentMapper assessmentMapper;

    @Override
    @Transactional
    public AssessmentResponse createAssessment(AssessmentCreateRequest req) {
        Course course = courseRepo.findById(req.courseId()).orElseThrow(()->new EntityNotFoundException("course with id "+
                req.courseId()+" not found"));
        Student student = studentRepo.findById(req.studentId()).orElseThrow(()->new EntityNotFoundException("student with" +
                " id "+req.studentId()+" not found"));

        if(!course.isActive()){
            throw new IllegalStateException("course with id "+req.courseId()+" is not active");
        }
        Assessment assessment = Assessment.builder().student(student).course(course).type(req.type()).
                score(req.score()).takenAt(req.takenAt()).build();
        return assessmentMapper.toResponse(assessmentRepo.save(assessment));
    }

    @Override
    @Transactional
    public AssessmentResponse updateAssessment(UUID id, AssessmentUpdateRequest req) {
        Assessment assessment = assessmentRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("assessment" +
                " with id "+id+" not found"));
        assessment.setScore(req.score());
        return assessmentMapper.toResponse(assessmentRepo.save(assessment));
    }

    @Override
    @Transactional(readOnly = true)
    public AssessmentResponse findById(UUID id) {
        return assessmentRepo.findById(id).map(assessmentMapper::toResponse).orElseThrow(()->
                new  EntityNotFoundException("assessment with id "+id+" not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssessmentResponse> findAll() {
        return assessmentRepo.findAll().stream().map(assessmentMapper::toResponse).toList();
    }
}
