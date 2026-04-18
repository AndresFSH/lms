package edu.unimag.lms.services.impl;

import edu.unimag.lms.dto.InstructorProfileDto.*;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.InstructorProfile;
import edu.unimag.lms.mappers.InstructorProfileMapper;
import edu.unimag.lms.repositories.InstructorProfileRepository;
import edu.unimag.lms.repositories.InstructorRepository;
import edu.unimag.lms.services.interfaces.InstructorProfileService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InstructorProfileServiceImpl implements InstructorProfileService {

    private final InstructorProfileRepository instructorProfileRepo;
    private final InstructorRepository instructorRepo;
    private final InstructorProfileMapper instructorProfileMapper;

    @Override
    @Transactional
    public InstructorProfileResponse createInstructorProfile(InstructorProfileCreateRequest req) {
        Instructor instructor = instructorRepo.findById(req.instructorId()).orElseThrow(()->
                new EntityNotFoundException("Instructor with id "+req.instructorId()+" not found"));
        InstructorProfile instructorProfile = InstructorProfile.builder().instructor(instructor).phone(req.phone()).
                bio(req.bio()).build();
        return instructorProfileMapper.toResponse(instructorProfileRepo.save(instructorProfile));
    }

    @Override
    @Transactional
    public InstructorProfileResponse updateInstructorProfile(UUID id, InstructorProfileUpdateRequest req) {
        InstructorProfile instructorProfile = instructorProfileRepo.findById(id).orElseThrow(()->
                new EntityNotFoundException("Instructor with id "+id+" not found"));
        if(req.bio() != null) instructorProfile.setBio(req.bio());
        if(req.phone() != null) instructorProfile.setPhone(req.phone());
        return instructorProfileMapper.toResponse(instructorProfileRepo.save(instructorProfile));
    }

    @Override
    @Transactional(readOnly = true)
    public InstructorProfileResponse findById(UUID id) {
        return instructorProfileRepo.findById(id).map(instructorProfileMapper::toResponse).orElseThrow(()->
                new EntityNotFoundException("Instructor with id "+id+" not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InstructorProfileResponse> findAll() {
        return instructorProfileRepo.findAll().stream().map(instructorProfileMapper::toResponse).toList();
    }
}
