package com.example.kisaandisha.enities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "experts")
@Data
public class Expert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type;

    private String district;

    private String phone;

    private String specialization;

    private Integer experienceYears;

    // Getters and Setters
}