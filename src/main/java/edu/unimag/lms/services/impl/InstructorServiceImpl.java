package edu.unimag.lms.services.impl;

import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.mappers.InstructorMapper;
import edu.unimag.lms.repositories.InstructorRepository;
import edu.unimag.lms.services.interfaces.InstructorService;
import edu.unimag.lms.dto.InstructorDto.*;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepo;
    private final InstructorMapper instructorMapper;

    @Override
    @Transactional
    public InstructorResponse createInstructor(InstructorCreateRequest req) {
        if(instructorRepo.findByEmail(req.email()).isPresent()) {
            throw new IllegalStateException("Instructor with email " + req.email() + " already exists");
        }
        Instructor instructor = instructorMapper.toEntity(req);
        instructor.setCreatedAt(Instant.now());
        return instructorMapper.toResponse(instructorRepo.save(instructor));

    }

    @Override
    @Transactional
    public InstructorResponse updateInstructor(UUID id, InstructorUpdateRequest req) {
        Instructor instructor = instructorRepo.findById(id).orElseThrow(()->
                new EntityNotFoundException("Instructor with id " + id + " not found"));
        if (req.email() != null && !req.email().equals(instructor.getEmail())) {
            if (instructorRepo.findByEmail(req.email()).isPresent())
                throw new IllegalStateException("Instructor with email " + req.email() + " already exists");
            instructor.setEmail(req.email());
        }
        instructor.setUpdatedAt(Instant.now());
        return instructorMapper.toResponse(instructorRepo.save(instructor));
    }

    @Override
    @Transactional(readOnly = true)
    public InstructorResponse findById(UUID id) {
        return instructorRepo.findById(id).map(instructorMapper::toResponse).orElseThrow(()->
                new EntityNotFoundException("Instructor with id " + id + " not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InstructorResponse> findAll() {
        return instructorRepo.findAll().stream().map(instructorMapper::toResponse).toList();
    }
}
