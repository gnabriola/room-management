package com.roombooking.app.model;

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
public class Room {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    private String name;
    private int capacity;
    private String description;
    private int cost;
    private int floorNo;
    private boolean isAvailable;

    @OneToMany(mappedBy = "room")
    private List<BookRecord> bookRecords;

    @ManyToMany(mappedBy = "rooms", cascade = CascadeType.ALL)
    private List<Facility> facilities;
}
