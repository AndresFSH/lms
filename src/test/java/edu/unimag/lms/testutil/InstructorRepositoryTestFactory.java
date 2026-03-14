package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.entities.InstructorProfile;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.repositories.InstructorRepository;

import java.time.Instant;

public class InstructorRepositoryTestFactory {

    public static Instructor save(InstructorRepository insRepo, String email,
                                  String fullName, Instant createdAt, Instant updatedAt) {
        return insRepo.save(Instructor.builder().email(email).fullName(fullName)
                .createdAt(createdAt).updatedAt(updatedAt).build());
    }

    public static Instructor save(InstructorRepository insRepo) {
        return insRepo.save(Instructor.builder().email("prof@lms.com").fullName("prof")
                .createdAt(Instant.now()).build());
    }

    public static Instructor save(InstructorRepository insRepo, Instant createdAt) {
        return insRepo.save(Instructor.builder().email("prof@lms.com")
                .fullName("prof").createdAt(createdAt).build());
    }

    public static Instructor save(InstructorRepository insRepo, String email, String fullName) {
        return insRepo.save(Instructor.builder().email(email)
                .fullName(fullName).createdAt(Instant.now()).build());
    }

    public static Instructor save(InstructorRepository insRepo, Instant createdAt,
                                  Instant updatedAt) {
        return insRepo.save(Instructor.builder().email("prof@lms.com").fullName("prof")
                .createdAt(createdAt).updatedAt(updatedAt).build());
    }

}
