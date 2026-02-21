package com.roombooking.app.model;

import jakarta.persistence.*;

@Entity
public class Feedback {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private StudentProfile student;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private BookRecord bookRecord;

    private String text;
    private int rate;
}
