package com.roombooking.app.dto;

import com.roombooking.app.model.*;

import java.util.List;

public class StudentDTO {

    private int id;

    private String username;
    private String fullName;
    private String email;
    private String password;
    private Role role;

    private int age;
    private String faculty;
    private int yearOfStudy;
    private double averageGrade;
    private StudentDegree degree;
    private boolean isUniversityActive;

    private List<FeedbackDTO> feedbacks;

    private List<BookRecordDTO> bookRecords;

}
