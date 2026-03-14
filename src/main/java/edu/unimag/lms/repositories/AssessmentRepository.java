package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Assessment;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface AssessmentRepository extends JpaRepository<Assessment, UUID> {

    List<Assessment> findByStudentAndCourse(Student student, Course course);
    List<Assessment> findByStudent_IdAndTakenAtBetween(UUID studentId, Instant startDate, Instant endDate);

}
