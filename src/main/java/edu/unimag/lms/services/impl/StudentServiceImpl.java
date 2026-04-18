package edu.unimag.lms.services.impl;

import edu.unimag.lms.dto.StudentDto.*;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.mappers.StudentMapper;
import edu.unimag.lms.repositories.StudentRepository;
import edu.unimag.lms.services.interfaces.StudentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepo;
    private final StudentMapper studentMapper;

    @Override
    @Transactional
    public StudentResponse createStudent(StudentCreateRequest req) {
        if(studentRepo.findByEmail(req.email()).isPresent()) {
            throw new IllegalStateException("Student with email " + req.email() + " already exists");
        }
        Student student = studentMapper.toEntity(req);
        student.setCreatedAt(Instant.now());
        return  studentMapper.toResponse(studentRepo.save(student));
    }

    @Override
    @Transactional
    public StudentResponse updateStudent(UUID id, StudentUpdateRequest req) {
        Student student = studentRepo.findById(id).orElseThrow(()->
                new EntityNotFoundException("Student with id " + id + " not found"));
        if (req.email() != null && !req.email().equals(student.getEmail())) {
            if (studentRepo.findByEmail(req.email()).isPresent()) {
                throw new IllegalStateException("Student with email " + req.email() + " already exists");
            }
            student.setEmail(req.email());
        }
        student.setUpdatedAt(Instant.now());
        return studentMapper.toResponse(studentRepo.save(student));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse findById(UUID id) {
        return studentRepo.findById(id).map(studentMapper::toResponse).orElseThrow(()->
                new EntityNotFoundException("Student with id " + id + " not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return studentRepo.findAll().stream().map(studentMapper::toResponse).toList();
    }
}
