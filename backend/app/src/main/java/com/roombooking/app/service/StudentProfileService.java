package com.roombooking.app.service;

import com.roombooking.app.model.StudentDegree;
import com.roombooking.app.model.StudentProfile;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class StudentProfileService {

    public StudentProfile buildStudentProfile(int age, String faculty,
                                              int yearOfStudy,
                                              double averageGrade,
                                              String degree,
                                              boolean isUniversityActive) {
        StudentProfile studentProfile = new StudentProfile();

        studentProfile.setAge(age);
        studentProfile.setFaculty(faculty);
        studentProfile.setYearOfStudy(yearOfStudy);
        studentProfile.setAverageGrade(averageGrade);
        studentProfile.setDegree(StudentDegree.valueOf(degree));
        studentProfile.setUniversityActive(isUniversityActive);

        return studentProfile;
    }

}
