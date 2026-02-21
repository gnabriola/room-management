package com.roombooking.app.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name="user_id")
    private int id;

    private String username;
    private String fullName;
    private String email;
    private String password;
    private Role role;

    @Nullable
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private StudentProfile studentProfile;

    @NoArgsConstructor
    public static class Builder {
        private String username;
        private String fullName;
        private String email;
        private String password;
        private Role role;
        private StudentProfile studentProfile;


        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public Builder studentProfile(StudentProfile studentProfile) {
            this.studentProfile = studentProfile;
            return this;
        }

        public User build() {
            User user = new User();

            user.setFullName(this.fullName);
            user.setUsername(this.username);
            user.setEmail(this.email);
            user.setRole(this.role);
            user.setPassword(this.password);
            user.setStudentProfile(this.studentProfile);

            return user;
        }
    }

}
