package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.InstructorProfile;
import edu.unimag.lms.testutil.CourseRepositoryTestFactory;
import edu.unimag.lms.testutil.InstructorProfileRepositoryTestFactory;
import edu.unimag.lms.testutil.InstructorRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class  InstructorProfileRepositoryTest extends AbstractRepositoryIT {

    @Autowired InstructorRepository insRepo;
    @Autowired InstructorProfileRepository insProfRepo;

    @Test @DisplayName("Guarda y obtiene por id")
    void shouldCreateAndFindById() {
        //Given
        var instructor = InstructorRepositoryTestFactory.save(insRepo);
        var saved = InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor);

        //When -> Then
        assertThat(insProfRepo.findById(saved.getId())).isPresent().get()
                .extracting(InstructorProfile::getId).isEqualTo(saved.getId());
    }

    @Test @DisplayName("InstructorProfile: encuentra por palabras clave en bio")
    void shouldFindByBioContainingIgnoreCase() {
        //Given
        var instructor1 = InstructorRepositoryTestFactory.save(insRepo,"prof1@lms.com", "prof1");
        var instructor2 = InstructorRepositoryTestFactory.save(insRepo,"prof2@lms.com", "prof2");
        InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor1, "Included");
        InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor2, "excluded");

        //When
        Pageable pageable = PageRequest.of(0, 10);
        var result = insProfRepo.findByBioContainingIgnoreCase("included", pageable);

        //Then
        assertThat(result.getContent()).hasSize(1).extracting(InstructorProfile::getBio)
                .allMatch(bio->bio.toLowerCase().contains("included"));
        assertThat(result.getTotalElements()).isEqualTo(1L);
    }

    @Test @DisplayName("InstructorProfile: encuentra por email del instructor")
    void shouldFindByInstructor_Email() {
        //Given
        var instructor1 = InstructorRepositoryTestFactory.save(insRepo,"prof1@lms.com", "prof1");
        var instructor2 = InstructorRepositoryTestFactory.save(insRepo,"prof2@lms.com", "prof2");
        InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor1);
        InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor2);

        //When
        var result = insProfRepo.findByInstructor_Email("prof1@lms.com");

        //Then
        assertThat(result).isPresent().get().extracting(ip -> ip.getInstructor().getEmail())
                .isEqualTo(instructor1.getEmail());
    }

    @Test @DisplayName("InstructorProfile: encuentra perfiles creados en un rango de fechas")
    void shouldFindByCreatedAtBetween() {
        //Given
        var start = Instant.parse("2024-01-01T00:00:00.00Z");
        var end =Instant.parse("2024-12-31T23:59:59.999Z");
        var inside = Instant.parse("2024-03-09T05:30:00.00Z");
        var outside = Instant.parse("2025-04-01T00:00:00.00Z");
        var instructor1 = InstructorRepositoryTestFactory.save(insRepo,"prof1@lms.com",
                "prof1",inside,null);
        var instructor2 = InstructorRepositoryTestFactory.save(insRepo,"prof2@lms.com",
                "prof2",outside,null);
        InstructorProfileRepositoryTestFactory.save(insProfRepo, instructor1);
        InstructorProfileRepositoryTestFactory.save(insProfRepo, instructor2);

        //When
        var result = insProfRepo.findByCreatedAtBetween(start, end);

        //Then
        assertThat(result).hasSize(1).allSatisfy(ip -> assertThat(
                ip.getInstructor().getCreatedAt()).isAfterOrEqualTo(start).isBeforeOrEqualTo(end));
    }

    @Test @DisplayName("InstructorProfile: Actualiza correctamente la bio")
    void shouldUpdateBio(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(insRepo);
        var saved = InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor);

        //When
        saved.setBio("new bio");
        insProfRepo.save(saved);

        //Then
        assertThat(insProfRepo.findById(saved.getId())).isPresent().get()
                .extracting(InstructorProfile::getBio).isEqualTo("new bio");
    }

    @Test @DisplayName("InstructorProfile: Elimina correctamente")
    void shouldDelete(){
        //Given
        var instructor = InstructorRepositoryTestFactory.save(insRepo);
        var saved = InstructorProfileRepositoryTestFactory.save(insProfRepo,instructor);

        //When
        insProfRepo.delete(saved);

        //Then
        assertThat(insProfRepo.findById(saved.getId())).isEmpty();
    }
}