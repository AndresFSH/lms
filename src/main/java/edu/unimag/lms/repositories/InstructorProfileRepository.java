package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.InstructorProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InstructorProfileRepository extends JpaRepository<InstructorProfile, UUID> {

    Page<InstructorProfile> findByBioContainingIgnoreCase(String bio, Pageable pageable);
    @Query("select ip from InstructorProfile ip " +
            "join ip.instructor i " +
            "where i.email = :email")
    Optional<InstructorProfile> findByInstructor_Email(@Param("email") String email);

    @Query("select ip from InstructorProfile ip " +
            "join ip.instructor i " +
            "where i.createdAt between :start and :end")
    List<InstructorProfile> findByCreatedAtBetween(@Param("start") Instant start, @Param("end") Instant end);

}
