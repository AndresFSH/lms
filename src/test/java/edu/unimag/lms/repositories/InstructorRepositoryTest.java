package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.testutil.InstructorRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

public class InstructorRepositoryTest extends AbstractRepositoryIT{

    @Autowired
    InstructorRepository instructorRepo;

    @Test @DisplayName("Instructor: guarda y obtiene por id")
    void shouldSaveAndFindById(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);

        //When->Then
        assertThat(instructorRepo.findById(instructor.getId())).isPresent().get()
                .extracting(Instructor::getId).isEqualTo(instructor.getId());
    }

    @Test @DisplayName("Instructor: encuentra por nombre")
    void shouldFindByFullName(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);

        //When
        var result = instructorRepo.findByFullName(instructor.getFullName());

        //Then
        assertThat(result).isPresent().get().extracting(Instructor::getId)
                .isEqualTo(instructor.getId());
        /*Aqui usamos getId, ya que puede haber dos instructores con el mismo nombre, por lo que
        validamos su unicidad mediante el id*/
    }

    @Test @DisplayName("Instructor: encuentra por email")
    void  shouldFindByEmail(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        //When
        var result = instructorRepo.findByEmail(instructor.getEmail());
        //Then
        assertThat(result).isPresent().get().extracting(Instructor::getEmail)
                .isEqualTo(instructor.getEmail());
        /*Aqui usamos getEmail, ya que no puede haber dos instructores con el mismo email, por lo que
        es suficiente validar unicidad mediante email*/
    }

    @Test @DisplayName("Instructor: Actualiza correctamente el email")
    void shouldUpdateEmail(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        //When
        instructor.setEmail("prof@lms.new");
        instructor.setUpdatedAt(Instant.now());
        instructorRepo.save(instructor);
        //Then
        assertThat(instructorRepo.findById(instructor.getId())).isPresent().get().
                extracting(Instructor::getEmail).isEqualTo(instructor.getEmail());
    }

    @Test @DisplayName("Instructor: Elimina correctamente")
    void shouldDeleteInstructor(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(instructorRepo);
        //When
        instructorRepo.delete(instructor);
        //Then
        assertThat(instructorRepo.findById(instructor.getId())).isEmpty();
    }

}
