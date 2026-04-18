package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.InstructorProfileDto.*;

import java.util.List;
import java.util.UUID;

public interface InstructorProfileService {

    InstructorProfileResponse createInstructorProfile(InstructorProfileCreateRequest req);
    InstructorProfileResponse updateInstructorProfile(UUID id, InstructorProfileUpdateRequest req);
    InstructorProfileResponse findById(UUID id);
    List<InstructorProfileResponse> findAll();

}
