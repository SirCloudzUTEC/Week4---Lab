package com.example.demo.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos propios
    private String firstName;
    private String lastName;
    private LocalDate birthday;
    private Double hourlyWage;
    private String email;

    // ______________________________________________________________________________________
    // Atributos compartidos
    // Conectar Teacher con Course
    @ManyToMany(mappedBy = "teachers")
    private List<Course> courses;

}
