package com.microcourses.microcourses.controller;

import com.microcourses.microcourses.dto.CourseDTO;
import com.microcourses.microcourses.model.Course;
import com.microcourses.microcourses.model.Lesson;
import com.microcourses.microcourses.model.User;
import com.microcourses.microcourses.service.CourseService;
import com.microcourses.microcourses.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<Course> createCourse(@RequestBody CourseDTO dto, Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        Course course = courseService.createCourse(user, dto);
        return ResponseEntity.ok(course);
    }

    @GetMapping("/published")
    public ResponseEntity<List<Course>> getPublishedCourses() {
        List<Course> courses = courseService.getAllPublishedCourses();
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/{courseId}/lessons")
    public ResponseEntity<List<Lesson>> getLessons(@PathVariable Long courseId) {
        List<Lesson> lessons = courseService.getLessonsForCourse(courseId);
        return ResponseEntity.ok(lessons);
    }
}
