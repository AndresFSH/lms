package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Enrollment;
import edu.unimag.lms.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {

    List<Enrollment> findDistinctByCourse(Course course);
    List<Enrollment> findDistinctByStudent(Student student);
    long countDistinctStudentByCourse(Course course);

    @Query("select distinct e.course from Enrollment e " +
            "where e.student.id = :studentId " +
            "and lower(e.status) = 'active'")
    List<Course> findDistinctActiveCoursesEnrollmentsByStudentId(@Param("studentId") UUID studentId);

}
