package edu.unimag.lms.repositories;

import edu.unimag.lms.entities.Lesson;
import edu.unimag.lms.testutil.CourseRepositoryTestFactory;
import edu.unimag.lms.testutil.InstructorRepositoryTestFactory;
import edu.unimag.lms.testutil.LessonRepositoryTestFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

class LessonRepositoryTest extends AbstractRepositoryIT {

    @Autowired InstructorRepository instructorRepo;
    @Autowired CourseRepository courseRepo;
    @Autowired LessonRepository lessonRepo;

    @Test @DisplayName("Lesson: Guarda y encuentra por id")
    void saveAndFindById(){
        //Given
        var instructor= InstructorRepositoryTestFactory.save(instructorRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo,instructor);
        var saved = LessonRepositoryTestFactory.save(lessonRepo,course);
        //When
        var result = lessonRepo.findById(saved.getId());
        //Then
        assertThat(result).isPresent().get().extracting(Lesson::getId)
                .isEqualTo(saved.getId());
    }

    @Test @DisplayName("Lesson: Encuentra los cursos y organiza ascendentemente")
    void shouldFindByCourseOrderByOrderIndexAsc() {
        //Given
        var instructor= InstructorRepositoryTestFactory.save(instructorRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo,instructor, "title1");
        var lesson1 = LessonRepositoryTestFactory.save(lessonRepo,course,"title1",2);
        var lesson2 = LessonRepositoryTestFactory.save(lessonRepo,course,"title2",1);
        var lesson3 = LessonRepositoryTestFactory.save(lessonRepo,course,"title3",3);
        //When
        var result =  lessonRepo.findByCourseOrderByOrderIndexAsc(course);
        //Then
        assertThat(result).hasSize(3).extracting(Lesson::getOrderIndex).containsExactly(1,2,3);
    }

    @Test @DisplayName("Lesson: Cuenta las lecciones por curso")
    void shouldCountByCourse() {
        //Given
        var instructor= InstructorRepositoryTestFactory.save(instructorRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo,instructor, "title1");
        var lesson1 = LessonRepositoryTestFactory.save(lessonRepo,course,"title1",2);
        var lesson2 = LessonRepositoryTestFactory.save(lessonRepo,course,"title2",1);
        var lesson3 = LessonRepositoryTestFactory.save(lessonRepo,course,"title3",3);
        //When
        var result = lessonRepo.countByCourse(course);
        //Then
        assertThat(result).isEqualTo(3L);
    }

    @Test @DisplayName("Lesson: Actualiza correctamente el titulo")
    void shouldUpdateTitle(){
        //Given
        var instructor= InstructorRepositoryTestFactory.save(instructorRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo,instructor);
        var saved = LessonRepositoryTestFactory.save(lessonRepo,course,"title1",2);
        //When
        saved.setTitle("newTitle");
        lessonRepo.save(saved);
        var result = lessonRepo.findById(saved.getId());
        //Then
        assertThat(result).isPresent().get().extracting(Lesson::getTitle).isEqualTo("newTitle");
    }

    @Test @DisplayName("Lesson: Borra correctamente")
    void shouldDeleteLesson(){
        //Given
        var instructor= InstructorRepositoryTestFactory.save(instructorRepo);
        var course = CourseRepositoryTestFactory.save(courseRepo,instructor);
        var lesson = LessonRepositoryTestFactory.save(lessonRepo,course);
        //When
        lessonRepo.delete(lesson);
        var result = lessonRepo.findById(lesson.getId());
        //Then
        assertThat(result).isEmpty();
    }

}