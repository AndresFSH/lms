package edu.unimag.lms.testutil;

import edu.unimag.lms.entities.Course;
import edu.unimag.lms.entities.Lesson;
import edu.unimag.lms.repositories.LessonRepository;

public class LessonRepositoryTestFactory {

    public static Lesson save(LessonRepository lessonRepo, Course course, String title, int orderIndex) {
        return lessonRepo.save(Lesson.builder().course(course).title(title).orderIndex(orderIndex).build());
    }

    public static Lesson save(LessonRepository lessonRepo, Course course) {
        return lessonRepo.save(Lesson.builder().course(course).title("title").orderIndex(1).build());
    }

    public static Lesson save(LessonRepository lessonRepo, Course course, int orderIndex) {
        return lessonRepo.save(Lesson.builder().course(course).title("title").orderIndex(orderIndex).build());
    }

}
