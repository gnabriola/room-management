package com.roombooking.app.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class StudentProfile {

    @Id
    private int id; // the same id as User

    private int age;
    private String faculty;
    private int yearOfStudy;
    private double averageGrade;
    private StudentDegree degree;
    private boolean isUniversityActive;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Feedback> feedbacks;

    @ManyToMany(mappedBy = "guests", cascade = CascadeType.ALL)
    private List<BookRecord> bookRecords;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;
}
