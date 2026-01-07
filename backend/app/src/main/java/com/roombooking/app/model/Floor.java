package com.roombooking.app.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Floor {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    private int roomNumber;

    @OneToMany(mappedBy = "floor")
    private List<Room> rooms = new ArrayList<>();

    private Boolean isElevatorAvailable;
    private String planPath;
}
