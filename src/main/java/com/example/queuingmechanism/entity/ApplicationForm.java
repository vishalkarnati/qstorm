package com.example.queuingmechanism.entity;


import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "application_forms")
public class ApplicationForm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    @Column(nullable = false, unique = true)
    private String phone;
    private String message;
}
