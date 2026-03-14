package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InstructorRepository extends JpaRepository<Instructor, UUID> {

    Optional<Instructor> findByFullName(String fullName);
    Optional<Instructor> findByEmail(String email);

}
