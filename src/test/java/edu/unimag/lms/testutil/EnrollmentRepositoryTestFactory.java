package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Enrollment;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.repositories.EnrollmentRepository;

import java.time.Instant;

public class EnrollmentRepositoryTestFactory {

    public static Enrollment save(EnrollmentRepository enrollRepo, Student student, Course course,
                                  String status, Instant enrolledAt) {
        return enrollRepo.save(Enrollment.builder().student(student).course(course)
                .status(status).enrolledAt(enrolledAt).build());
    }

    public static Enrollment save(EnrollmentRepository enrollRepo, Student student, Course course,
                                  String status) {
        return enrollRepo.save(Enrollment.builder().student(student).course(course)
                .status(status).enrolledAt(Instant.now()).build());
    }

    public static Enrollment save(EnrollmentRepository enrollRepo, Student student, Course course) {
        return enrollRepo.save(Enrollment.builder().student(student).course(course)
                .status("status").enrolledAt(Instant.now()).build());
    }

}
