package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Assessment;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.testutil.AssessmentRepositoryTestFactory;
import edu.unimag.lms.testutil.CourseRepositoryTestFactory;
import edu.unimag.lms.testutil.InstructorRepositoryTestFactory;
import edu.unimag.lms.testutil.StudentRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class AssessmentRepositoryTest extends AbstractRepositoryIT{

    @Autowired
    AssessmentRepository assessmentRepo;

    @Autowired
    StudentRepository studentRepo;

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    InstructorRepository instructorRepo;

    @Test
    @DisplayName("Assessment: Guarda y obtiene por id")
    void shouldSaveAndFindById(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo, instructor);
        var saved = AssessmentRepositoryTestFactory.save(assessmentRepo, student, course);

        //When->Then
        assertThat(assessmentRepo.findById(saved.getId())).isPresent().get()
                .extracting(Assessment::getId).isEqualTo(saved.getId());
    }

    @Test
    @DisplayName("Assessment: Encuentra por estudiante y curso")
    void shouldFindByStudentAndCourse(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student1 = StudentRepositoryTestFactory.save(studentRepo);
        var student2 = StudentRepositoryTestFactory.save(studentRepo,"stud2@lms.com",
                "stud2",Instant.now());
        var course = CourseRepositoryTestFactory.save(courseRepo, instructor);
        ////guarda registros del estudiante 2
        AssessmentRepositoryTestFactory.save(assessmentRepo, student1, course);
        AssessmentRepositoryTestFactory.save(assessmentRepo, student1, course, "quiz",
                65, Instant.now());
        ////guarda registros del estudiante (no se va a incluir)
        AssessmentRepositoryTestFactory.save(assessmentRepo,student2, course);

        //When->Then
        var result = assessmentRepo.findByStudentAndCourse(student1, course);
        assertThat(result).hasSize(2);
        assertThat(result).extracting(a -> a.getStudent().getId())
                .containsOnly(student1.getId());
        assertThat(result).extracting(a -> a.getCourse().getId())
                .containsOnly(course.getId());
    }

    @Test
    @DisplayName("Assessment: Encuentra por StudentId en un rango de fechas")
    void shouldFindByStudent_IdAndTakenAtBetween(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo, instructor);
        ////Inicializa fechas
        var start = Instant.parse("2024-01-01T00:00:00.00Z");
        var end =Instant.parse("2024-12-31T23:59:59.999Z");
        var inside = Instant.parse("2024-03-09T05:30:00.00Z");
        var outside = Instant.parse("2025-04-01T00:00:00.00Z");
        ////Crea asssessmentes
        AssessmentRepositoryTestFactory.save(assessmentRepo, student, course, "quiz", 73, inside);
        AssessmentRepositoryTestFactory.save(assessmentRepo, student, course, "test", 98, outside);

        //When->Then
        var result = assessmentRepo.findByStudent_IdAndTakenAtBetween(student.getId(), start, end);
        assertThat(result).hasSize(1).allSatisfy(a->assertThat(
                a.getTakenAt()).isAfterOrEqualTo(start).isBeforeOrEqualTo(end));
    }

    @Test
    @DisplayName("Assessment: Actualiza correctamente el score")
    void shouldUpdateScore(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo, instructor);
        var saved = AssessmentRepositoryTestFactory.save(assessmentRepo, student, course);

        //When
        saved.setScore(52);
        assessmentRepo.save(saved);
        //Then
        assertThat(assessmentRepo.findById(saved.getId())).isPresent().get()
                .extracting(Assessment::getScore).isEqualTo(52);
    }

    @Test
    @DisplayName("Assessment: Borra correctamente")
    void shouldDeleteAssessment(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo, instructor);
        var saved = AssessmentRepositoryTestFactory.save(assessmentRepo, student, course);

        //When
        assessmentRepo.delete(saved);
        //Then
        assertThat(assessmentRepo.findById(saved.getId())).isEmpty();
    }

}
