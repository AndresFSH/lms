package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.testutil.CourseRepositoryTestFactory;
import edu.unimag.lms.testutil.InstructorRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CourseRepositoryTest extends AbstractRepositoryIT{

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    InstructorRepository instructorRepo;

    @Test
    @DisplayName("Course: Guarda y obtiene por id")
    void shouldSaveAndFindById() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var saved = CourseRepositoryTestFactory.save(courseRepo, instructor);

        //When->Then
        assertThat(courseRepo.findById(saved.getId())).isPresent().get()
                .extracting(Course::getId).isEqualTo(saved.getId());
    }

    @Test
    @DisplayName("Course: Encuentra por instructor")
    void shouldFindByInstructor() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var saved = CourseRepositoryTestFactory.save(courseRepo, instructor);

        //When
        var result = courseRepo.findByInstructor(saved.getInstructor());
        //Then
        verifyInstructorOnCourse(result, instructor, 1);
    }

    @Test
    @DisplayName("Course: Encuentra con unicidad por estatus")
    void shouldFindDistinctByStatus() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        CourseRepositoryTestFactory.save(courseRepo, instructor,"title1");
        CourseRepositoryTestFactory.save(courseRepo, instructor,"title2");
        CourseRepositoryTestFactory.save(courseRepo, instructor,"title3","status2");

        //When->Then
        var result = courseRepo.findDistinctByStatus("status");
        assertThat(result).hasSize(2).extracting(Course::getStatus).containsOnly("status");
        assertThat(result).extracting(Course::getId).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("Course: Encuentra cursos activos por instructor")
    void shouldFindByActiveTrueAndInstructor_Id() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        CourseRepositoryTestFactory.save(courseRepo, instructor, true);
        CourseRepositoryTestFactory.save(courseRepo, instructor, false);

        //When
        var result = courseRepo.findByActiveTrueAndInstructor_Id(instructor.getId());

        //Then
        verifyInstructorOnCourse(result, instructor,1 );
        assertThat(result).extracting(Course::isActive).containsOnly(true);
    }

    @Test
    @DisplayName("Course: Actualiza correctamente el status")
    void shouldUpdateStatus() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var saved = CourseRepositoryTestFactory.save(courseRepo, instructor);

        //When
        saved.setStatus("status2");
        saved.setUpdatedAt(Instant.now());
        courseRepo.save(saved);

        //Then
        assertThat(courseRepo.findById(saved.getId())).isPresent().get()
                .extracting(Course::getStatus).isEqualTo("status2");
    }

    @Test
    @DisplayName("Course: Elimina correctamente")
    void shouldDeleteCourse() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var saved = CourseRepositoryTestFactory.save(courseRepo, instructor);

        //When
        courseRepo.delete(saved);
        //Then
        assertThat(courseRepo.findById(saved.getId())).isEmpty();
    }

    private void verifyInstructorOnCourse(List<Course> result, Instructor instructor, int expectedSize){
        assertThat(result).hasSize(expectedSize).extracting(c -> c.getInstructor()
                .getId()).containsOnly(instructor.getId());
    }
}
