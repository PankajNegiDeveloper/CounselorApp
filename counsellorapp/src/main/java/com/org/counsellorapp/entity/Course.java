package com.org.counsellorapp.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Course")
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Integer courseId;
    @Column (name = "course_name")
    private String courseName;
}
