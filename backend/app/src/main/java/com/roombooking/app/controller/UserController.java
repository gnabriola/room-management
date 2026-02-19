package com.roombooking.app.controller;

import com.roombooking.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/student")
    public ResponseEntity<String> saveUser(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("fullName") String fullName,
            @RequestParam("age") int age,
            @RequestParam("role") String role,
            @RequestParam("faculty") String faculty,
            @RequestParam("yearOfStudy") int yearOfStudy,
            @RequestParam("averageGrade") double averageGrade,
            @RequestParam("degree") String degree,
            @RequestParam("isUniversityActive") boolean isUniversityActive
            ) {

        return userService.saveStudent(
                username, password, fullName, age, role, faculty,
                yearOfStudy, averageGrade, degree, isUniversityActive
        );

    }

}
