package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Assessment;
import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Student;
import edu.unimag.lms.repositories.AssessmentRepository;

import java.time.Instant;

public class AssessmentRepositoryTestFactory {

    public static Assessment save(AssessmentRepository assesRepo, Student student
                , Course course,String type, int score, Instant takenAt) {
        return assesRepo.save(Assessment.builder().student(student).course(course)
                .type(type).score(score).takenAt(takenAt).build());
    }

    public static Assessment save(AssessmentRepository assessRepo, Student student, Course course){
        return assessRepo.save(Assessment.builder().student(student)
                .course(course).type("quiz").score(75).takenAt(Instant.now()).build());
    }

    public static Assessment save(AssessmentRepository assessRepo, Student student,
                                  Course course, Instant takenAt){
        return assessRepo.save(Assessment.builder().student(student)
                .course(course).type("quiz").score(75).takenAt(takenAt).build());
    }

}
