package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course, UUID> {

    List<Course> findByInstructor(Instructor instructor);
    List<Course> findDistinctByStatus(String status);
    List<Course> findByActiveTrueAndInstructor_Id(UUID instructorId);

}
