package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Enrollment;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.testutil.CourseRepositoryTestFactory;
import edu.unimag.lms.testutil.EnrollmentRepositoryTestFactory;
import edu.unimag.lms.testutil.InstructorRepositoryTestFactory;
import edu.unimag.lms.testutil.StudentRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

public class EnrollmentRepositoryTest extends AbstractRepositoryIT{

    @Autowired
    EnrollmentRepository enrollmentRepo;

    @Autowired
    StudentRepository studentRepo;

    @Autowired
    CourseRepository courseRepo;

    @Autowired
    InstructorRepository instructorRepo;

    @Test
    @DisplayName("Enrollment: Guarda y obtiene por Id")
    void shouldCreateAndFindById(){
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        //Given
        var student = studentRepo.save(Student.builder().email("stud@lms.com")
                .fullName("stud").createdAt(Instant.now()).build());
        var course = courseRepo.save(Course.builder().instructor(instructor).title("title")
                .status("status").active(true).createdAt(Instant.now()).build());
        var saved = enrollmentRepo.save(Enrollment.builder().student(student)
                .course(course).status("status").enrolledAt(Instant.now()).build());

        //When->Then
        assertThat(enrollmentRepo.findById(saved.getId())).isPresent().get()
                .extracting(Enrollment::getId).isEqualTo(saved.getId());
    }

    @Test
    @DisplayName("Enrollment: Encuentra enrollments unicos por curso")
    void shouldFindDistinctByCourse(){
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        //Given
        ////Estudiantes
        var student1 = StudentRepositoryTestFactory.save(studentRepo,"stud1@lms.com","stud1");
        var student2 = StudentRepositoryTestFactory.save(studentRepo,"stud2@lms.com","stud2");
        ////Cursos
        var course1 = CourseRepositoryTestFactory.save(courseRepo,instructor,"title1");
        var course2 = CourseRepositoryTestFactory.save(courseRepo,instructor,"title2");
        ////Enrollments de course1
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student1,course1);
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student2,course1);
        ////Enrollments de course2
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student1,course2);

        //When
        var result = enrollmentRepo.findDistinctByCourse(course1);
        assertThat(result).hasSize(2).extracting(e->e.getCourse().getId())
                .containsOnly(course1.getId());
        assertThat(result).extracting(Enrollment::getId).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("Enrollment: Encuentra enrollments unicos por estudiante")
    void shouldFindDistinctByStudent(){
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        //Given
        ////Estudiantes
        var student1 = StudentRepositoryTestFactory.save(studentRepo, "stud1@lms.com", "stud1");
        var student2 = StudentRepositoryTestFactory.save(studentRepo, "stud2@lms.com", "stud2");
        ////Cursos
        var course1 = CourseRepositoryTestFactory.save(courseRepo,instructor,"title1");
        var course2 = CourseRepositoryTestFactory.save(courseRepo,instructor,"title2");
        ////Enrollments de student1
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student1,course1);
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student1,course2);
        ////Enrollments de student2
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student2,course1);

        //When
        var result = enrollmentRepo.findDistinctByStudent(student1);
        //Then
        assertThat(result).hasSize(2).extracting(e-> e.getStudent().getId())
                .containsOnly(student1.getId());
        assertThat(result).extracting(Enrollment::getId).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("Enrollment: Cuenta los estudiantes de un curso")
    void shouldCountDistinctStudentByCourse(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student1 = StudentRepositoryTestFactory.save(studentRepo, "stud1@lms.com", "stud1");
        var student2 = StudentRepositoryTestFactory.save(studentRepo, "stud2@lms.com", "stud2");
        var course = CourseRepositoryTestFactory.save(courseRepo,instructor);
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student1,course);
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student2,course);

        //When
        var result = enrollmentRepo.countDistinctStudentByCourse(course);
        //Then
        assertThat(result).isEqualTo(2L);
    }

    @Test
    @DisplayName("Enrollment: Encuentra enrollments unicos activos a un curso por estudiante")
    void shouldFindDistinctActiveCoursesEnrollmentsByStudentId(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course1 = CourseRepositoryTestFactory.save(courseRepo,instructor,"title1");
        var course2  = CourseRepositoryTestFactory.save(courseRepo,instructor,"title2");
        ////cursos activos y duplicados
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student,course1,"active");
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student,course1,"active");
        ////curso inactivo
        EnrollmentRepositoryTestFactory.save(enrollmentRepo,student,course2,"inactive");
        //When
        var result = enrollmentRepo.findDistinctActiveCoursesEnrollmentsByStudentId(student.getId());
        //Then
        assertThat(result).hasSize(1).extracting(Course::getId).containsOnly(course1.getId());
        assertThat(result).extracting(Course::getId).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("Enrollment: Actualiza status correctamente")
    void shouldUpdateStatus(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course= CourseRepositoryTestFactory.save(courseRepo,instructor);
        var saved = EnrollmentRepositoryTestFactory.save(enrollmentRepo,student,course);

        //When
        saved.setStatus("inactive");
        enrollmentRepo.save(saved);

        //Then
        assertThat(enrollmentRepo.findById(saved.getId())).isPresent().get()
                .extracting(Enrollment::getStatus).isEqualTo("inactive");
    }

    @Test
    @DisplayName("Enrollment: Elimina correctamente")
    void shouldDeleteEnrollment(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        var student = StudentRepositoryTestFactory.save(studentRepo);
        var course= CourseRepositoryTestFactory.save(courseRepo,instructor);
        var saved = EnrollmentRepositoryTestFactory.save(enrollmentRepo,student,course);

        //When
        enrollmentRepo.delete(saved);

        //Then
        assertThat(enrollmentRepo.findById(saved.getId())).isEmpty();
    }

}
