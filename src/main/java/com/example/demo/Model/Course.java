package com.example.demo.Model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Atributos propios
    private String name;
    private  int weeklyHours;
    private String description;
    private int creditNumber;

    // _____________________________________________________________________________________________
    // Aca van los atributos importados

    // Conectar course y teacher
    @ManyToMany
    @JoinTable(
        name = "course_teacher",
        joinColumns = @JoinColumn(name = "course_id"),
        inverseJoinColumns = @JoinColumn (name = "teacher_id")
    )
    private List<Teacher> teacher;

    // Conectar Course y Student
    @ManyToMany(mappedBy = "courses")
    private List<Student> students;
}
