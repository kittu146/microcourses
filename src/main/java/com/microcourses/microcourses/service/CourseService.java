package com.microcourses.microcourses.service;

import com.microcourses.microcourses.dto.CourseDTO;
import com.microcourses.microcourses.model.Course;
import com.microcourses.microcourses.model.Lesson;
import com.microcourses.microcourses.model.User;
import com.microcourses.microcourses.repository.CourseRepository;
import com.microcourses.microcourses.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private LessonRepository lessonRepository;

    public Course createCourse(User creator, CourseDTO dto) {
        Course course = new Course();
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setCreator(creator);
        course.setPublished(dto.isPublished());
        course = courseRepository.save(course);

        if (dto.getLessons() != null) {
            for (CourseDTO.LessonDTO l : dto.getLessons()) {
                Lesson lesson = new Lesson();
                lesson.setTitle(l.getTitle());
                lesson.setContent(l.getContent());
                lesson.setOrderIndex(l.getOrderIndex());
                lesson.setCourse(course);
                lessonRepository.save(lesson);
            }
        }
        return course;
    }

    public List<Course> getAllPublishedCourses() {
        return courseRepository.findByPublishedTrue();
    }

    public List<Lesson> getLessonsForCourse(Long courseId) {
        return lessonRepository.findByCourseIdOrderByOrderIndex(courseId);
    }
}
