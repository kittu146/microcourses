package com.microcourses.microcourses.dto;

import lombok.Data;
import java.util.List;

@Data
public class CourseDTO {
    private String title;
    private String description;
    private boolean published;
    private List<LessonDTO> lessons;

    @Data
    public static class LessonDTO {
        private String title;
        private String content;
        private int orderIndex;
    }
}
