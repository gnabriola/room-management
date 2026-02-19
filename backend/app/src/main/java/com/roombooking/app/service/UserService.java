package com.roombooking.app.service;

import com.roombooking.app.model.Role;
import com.roombooking.app.model.StudentDegree;
import com.roombooking.app.model.StudentProfile;
import com.roombooking.app.model.User;
import com.roombooking.app.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private StudentProfileService studentProfileService;

    @Autowired
    private UserRepo repo;

    public ResponseEntity<String> saveStudent(
            String username, String password,
            String fullName, int age, String role,
            String faculty, int yearOfStudy,
            double averageGrade, String degree,
            boolean isUniversityActive
    ) {
        User user = new User.Builder()
                .fullName(fullName)
                .username(username)
                .password(password)
                .role(Role.valueOf(role))
                .build();

        StudentProfile studentProfile = studentProfileService.buildStudentProfile(
                age, faculty, yearOfStudy, averageGrade, degree, isUniversityActive
        );

        studentProfile.setUser(user);
        user.setStudentProfile(studentProfile);

        try {
            repo.save(user);
            return ResponseEntity.ok("Student successfully saved");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Exception while saving student");
        }
    }

}
