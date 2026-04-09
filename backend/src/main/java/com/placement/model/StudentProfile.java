package com.placement.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String skills;         // comma-separated
    private String resumePath;     // file path
    private String education;      // e.g. "B.Tech CSE, XYZ University"
    private String phone;
    private String address;
    private Double cgpa;
}
