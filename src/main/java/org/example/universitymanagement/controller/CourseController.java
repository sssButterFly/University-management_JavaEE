package org.example.universitymanagement.controller;

import org.example.universitymanagement.entity.Course;
import org.example.universitymanagement.entity.Lesson;
import org.example.universitymanagement.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    // 1. Создать курс
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    // 2. Добавить уроки к курсу (Task 3.3)
    @PostMapping("/{courseId}/lessons")
    public Course addLessonsToCourse(@PathVariable Long courseId, @RequestBody List<Lesson> lessons) {
        Course course = courseRepository.findById(courseId).orElseThrow();

        for (Lesson lesson : lessons) {
            lesson.setCourse(course); // Устанавливаем обратную связь
        }
        course.getLessons().addAll(lessons);

        return courseRepository.save(course);
    }

    // 3. Получить курс по ID
    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseRepository.findById(id).orElse(null);
    }
}
