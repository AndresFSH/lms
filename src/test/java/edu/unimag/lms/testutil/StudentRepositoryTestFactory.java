package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Student;
import edu.unimag.lms.repositories.StudentRepository;

import java.time.Instant;

public class StudentRepositoryTestFactory {

    public static Student save(StudentRepository stuRepo, String email, String fullName,
                               Instant createdAt) {
        return stuRepo.save(Student.builder().email(email).fullName(fullName).createdAt(createdAt).build());
    }

    public static Student save(StudentRepository stuRepo) {
        return stuRepo.save(Student.builder().email("stud@lms.com").fullName("stud")
                .createdAt(Instant.now()).build());
    }

    public static Student save(StudentRepository stuRepo, String email, String fullName) {
        return stuRepo.save(Student.builder().email(email).fullName(fullName)
                .createdAt(Instant.now()).build());
    }

    public static Student save(StudentRepository stuRepo, Instant createdAt) {
        return stuRepo.save(Student.builder().email("stud@lms.com").fullName("stud")
                .createdAt(createdAt).build());
    }

    public static Student save(StudentRepository stuRepo, Instant createdAt, Instant updatedAt) {
        return stuRepo.save(Student.builder().email("stud@lms.com").fullName("stud")
                .createdAt(createdAt).updatedAt(updatedAt).build());
    }

}
