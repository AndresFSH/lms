package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.EnrollmentDto.*;

import java.util.List;
import java.util.UUID;

public interface EnrollmentService {

    EnrollmentResponse createEnrollment(EnrollmentCreateRequest req);
    EnrollmentResponse updateEnrollment(UUID id, EnrollmentUpdateRequest req);
    EnrollmentResponse findById(UUID id);
    List<EnrollmentResponse> findAll();

}
