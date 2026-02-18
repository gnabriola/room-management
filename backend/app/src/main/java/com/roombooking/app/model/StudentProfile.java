package com.roombooking.app.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Fetch;

@Entity
public class StudentProfile {

    @Id
    private int id; // the same id as User

    private String faculty;
    private int yearOfStudy;
    private double averageGrade;
    private StudentDegree degree;
    private boolean isUniversityActive;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;
}
