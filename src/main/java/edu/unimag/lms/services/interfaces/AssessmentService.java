package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.AssessmentDto.*;

import java.util.List;
import java.util.UUID;

public interface AssessmentService {

    AssessmentResponse createAssessment(AssessmentCreateRequest req);
    AssessmentResponse updateAssessment(UUID id,AssessmentUpdateRequest req);
    AssessmentResponse findById(UUID id);
    List<AssessmentResponse> findAll();

}
