package org.example.universitymanagement.controller;

import org.example.universitymanagement.entity.Student;
import org.example.universitymanagement.entity.Course;
import org.example.universitymanagement.repository.StudentRepository;
import org.example.universitymanagement.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // 1. Сохранить студента вместе с профилем (Task 3.1)
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // 2. Найти студента по ID (Task 4)
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // 3. Назначить студента на курс (Task 3.2)
    @PostMapping("/{studentId}/courses/{courseId}")
    public Student enrollStudentInCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        student.getCourses().add(course); // Добавляем курс студенту
        return studentRepository.save(student);
    }
}