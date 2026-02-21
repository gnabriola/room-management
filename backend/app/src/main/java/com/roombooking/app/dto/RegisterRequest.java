package com.roombooking.app.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private int age;
    private String role;
    private String faculty;
    private int yearOfStudy;
    private double averageGrade;
    private String degree;
    private boolean isUniversityActive;
}
