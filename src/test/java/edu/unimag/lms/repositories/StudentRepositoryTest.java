package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Student;
import edu.unimag.lms.testutil.StudentRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class StudentRepositoryTest extends AbstractRepositoryIT {

    @Autowired StudentRepository studentRepo;

    @Test @DisplayName("Student: Guarda y busca por id")
    void shouldSaveAndFindById() {
        //Given
        var student = StudentRepositoryTestFactory.save(studentRepo);
        //When
        var result = studentRepo.findById(student.getId());
        //Then
        assertThat(result).isPresent().get().extracting(Student::getId)
                .isEqualTo(student.getId());
    }

    @Test @DisplayName("Student: Encuentra por email")
    void findByEmail() {
        //Given
        var student1 = StudentRepositoryTestFactory.save(studentRepo,"stud1@lms.com", "included");
        var student2 = StudentRepositoryTestFactory.save(studentRepo, "stud2@lms.com", "excluded");
        //When
        var result = studentRepo.findByEmail("stud1@lms.com");
        //Then
        assertThat(result).isPresent().get().extracting(Student::getEmail)
                .isEqualTo(student1.getEmail());
    }

    @Test @DisplayName("Student: Encuentra por nombre e ignora mayusculas")
    void findByFullNameContainingIgnoreCase() {
        //Given
        var student1 = StudentRepositoryTestFactory.save(studentRepo,"stud1@lms.com", "InCLudEd");
        var student2 = StudentRepositoryTestFactory.save(studentRepo, "stud2@lms.com", "excluded");
        //When
        var result = studentRepo.findByFullNameContainingIgnoreCase("included");
        //Then
        assertThat(result).hasSize(1).extracting(Student::getId)
                .containsOnly(student1.getId());
    }

    @Test @DisplayName("Student: Actualiza correctamente el email")
    void shouldUpdateEmail() {
        //Given
        var student = StudentRepositoryTestFactory.save(studentRepo);
        //When
        student.setEmail("stud1@lms.new");
        student.setUpdatedAt(Instant.now());
        studentRepo.save(student);

        var result = studentRepo.findById(student.getId());
        //Then
        assertThat(result).isPresent().get().extracting(Student::getEmail)
                .isEqualTo("stud1@lms.new");
    }

    @Test @DisplayName("Student: Borra correctamente")
    void shouldDeleteStudent() {
        //Given
        var student = StudentRepositoryTestFactory.save(studentRepo);
        //When
        studentRepo.delete(student);
        var result = studentRepo.findById(student.getId());
        //Then
        assertThat(result).isEmpty();
    }
}