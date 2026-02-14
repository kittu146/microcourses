package com.microcourses.microcourses.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String content;

    private int orderIndex; // lesson order

    @ManyToOne
    private Course course;
}
