package com.microcourses.microcourses.repository;

import com.microcourses.microcourses.model.Course;
import com.microcourses.microcourses.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCreator(User creator);
    List<Course> findByPublishedTrue();
}
