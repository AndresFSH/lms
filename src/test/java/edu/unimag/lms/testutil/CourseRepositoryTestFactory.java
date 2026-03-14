package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Instructor;
import edu.unimag.lms.repositories.CourseRepository;

import java.time.Instant;

public class CourseRepositoryTestFactory {

    public static Course save(CourseRepository courseRepo, Instructor instructor, String title,
                              String status, boolean active, Instant createdAt, Instant updatedAt) {
        return  courseRepo.save(Course.builder().instructor(instructor).title(title)
                .status(status).active(active).createdAt(createdAt).updatedAt(updatedAt).build());
    }

    public static Course save(CourseRepository courseRepo, Instructor instructor, String title) {
        return  courseRepo.save(Course.builder().instructor(instructor).title(title)
                .status("status").active(true).createdAt(Instant.now()).build());
    }

    public static Course save(CourseRepository courseRepo, Instructor instructor, String title, String status) {
        return  courseRepo.save(Course.builder().instructor(instructor).title(title)
                .status(status).active(true).createdAt(Instant.now()).build());
    }

    public static Course save(CourseRepository courseRepo, Instructor instructor) {
        return  courseRepo.save(Course.builder().instructor(instructor).title("title")
                .status("status").active(true).createdAt(Instant.now()).build());
    }

    public static Course save(CourseRepository courseRepo, Instructor instructor, boolean active) {
        return  courseRepo.save(Course.builder().instructor(instructor).title("title")
                .status("status").active(active).createdAt(Instant.now()).build());
    }

    public static Course save(CourseRepository courseRepo, Instructor instructor, Instant createdAt) {
        return  courseRepo.save(Course.builder().instructor(instructor).title("title")
                .status("status").active(true).createdAt(createdAt).build());
    }

    public static Course save(CourseRepository courseRepo, Instructor instructor, Instant createdAt,
                              Instant updatedAt) {
        return  courseRepo.save(Course.builder().instructor(instructor).title("title")
                .status("status").active(true).createdAt(createdAt).updatedAt(updatedAt).build());
    }

}
