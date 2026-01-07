package com.roombooking.app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Setter
@Getter
@Entity
@Table(name="systemuser")
public class User {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    private String username;
    private String password;
    private int age;
    private Role role;

    @ManyToMany(mappedBy = "guests")
    private List<BookRecord> bookRecords;

    public static class Builder {
        private int id;
        private String username;
        private String password;
        private int age;
        private Role role;
        private List<BookRecord> bookRecords;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public Builder bookRecords(List<BookRecord> bookRecords) {
            this.bookRecords = bookRecords;
            return this;
        }

        public User build() {
            return new User(
                    this.id,
                    this.username,
                    this.password,
                    this.age,
                    this.role,
                    this.bookRecords
            );
        }
    }

}
