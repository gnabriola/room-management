package com.roombooking.app.controller;

import com.roombooking.app.dto.RegisterRequest;
import com.roombooking.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @PostMapping("/student")
    public ResponseEntity<String> saveUser(@RequestBody RegisterRequest data) {

        return userService.saveStudent(
                data.getUsername(), data.getPassword(), data.getFullName(), data.getEmail(),
                data.getAge(), data.getFaculty(), data.getYearOfStudy(),
                data.getAverageGrade(), data.getDegree(), data.isUniversityActive()
        );

    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin")
    public ResponseEntity<String> saveAdmin(@RequestBody RegisterRequest data) {

        return userService.saveAdmin(data.getUsername(), data.getPassword(),
                data.getFullName(), data.getEmail());

    }



}
