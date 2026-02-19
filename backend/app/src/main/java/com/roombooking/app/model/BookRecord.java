package com.roombooking.app.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class BookRecord {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    private BookStatus status;

    private LocalDateTime bookDate;
    private LocalDateTime dueDate;

    @ManyToMany
    @JoinTable(
            name = "student_bookrecord",
            joinColumns = @JoinColumn(name = "bookrecord_id"),
            inverseJoinColumns = @JoinColumn(name = "studentprofile_id")
    )
    private List<StudentProfile> guests;

    @ManyToOne(fetch = FetchType.LAZY)
    private Room room;

    @OneToMany(mappedBy = "bookRecord")
    private List<Feedback> feedbacks;
}
