package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.InstructorDto.*;

import java.util.List;
import java.util.UUID;

public interface InstructorService {

    InstructorResponse createInstructor(InstructorCreateRequest req);
    InstructorResponse updateInstructor(UUID id, InstructorUpdateRequest req);
    InstructorResponse findById(UUID id);
    List<InstructorResponse> findAll();

}
