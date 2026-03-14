package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LessonRepository extends JpaRepository<Lesson, UUID> {

    List<Lesson> findByCourseOrderByOrderIndexAsc(Course course);
    long  countByCourse(Course course);

}
