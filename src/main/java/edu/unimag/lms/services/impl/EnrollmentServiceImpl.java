package edu.unimag.lms.services.impl;

import edu.unimag.lms.dto.EnrollmentDto.*;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Enrollment;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.mappers.EnrollmentMapper;
import edu.unimag.lms.repositories.CourseRepository;
import edu.unimag.lms.repositories.EnrollmentRepository;
import edu.unimag.lms.repositories.StudentRepository;
import edu.unimag.lms.services.interfaces.EnrollmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepo;
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;
    private final EnrollmentMapper enrollmentMapper;


    @Override
    @Transactional
    public EnrollmentResponse createEnrollment(EnrollmentCreateRequest req) {
        Course course = courseRepo.findById(req.courseId()).orElseThrow(()->
                new EntityNotFoundException("course with id: "+req.courseId()+" not found"));
        Student student = studentRepo.findById(req.studentId()).orElseThrow(()->
                new EntityNotFoundException("student with id: "+req.studentId()+" not found"));

        Enrollment enrollment = Enrollment.builder().student(student).course(course).status(req.status())
                .enrolledAt(Instant.now()).build();
        return enrollmentMapper.toResponse(enrollmentRepo.save(enrollment));
    }

    @Override
    @Transactional
    public EnrollmentResponse updateEnrollment(UUID id, EnrollmentUpdateRequest req) {
        Enrollment enrollment = enrollmentRepo.findById(id).orElseThrow(()->
                new EntityNotFoundException("enrollment with id: "+id+" not found"));
        enrollment.setStatus(req.status());
        return enrollmentMapper.toResponse(enrollmentRepo.save(enrollment));
    }

    @Override
    @Transactional(readOnly = true)
    public EnrollmentResponse findById(UUID id) {
        return enrollmentRepo.findById(id).map(enrollmentMapper::toResponse).orElseThrow(()
                ->new EntityNotFoundException("enrollment with id: "+id+" not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> findAll() {
        return enrollmentRepo.findAll().stream().map(enrollmentMapper::toResponse).toList();
    }
}
