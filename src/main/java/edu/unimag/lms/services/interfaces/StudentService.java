package edu.unimag.lms.services.interfaces;

import edu.unimag.lms.dto.StudentDto.*;

import java.util.List;
import java.util.UUID;

public interface StudentService {

    StudentResponse createStudent(StudentCreateRequest req);
    StudentResponse updateStudent(UUID id, StudentUpdateRequest req);
    StudentResponse findById(UUID id);
    List<StudentResponse> findAll();

}
