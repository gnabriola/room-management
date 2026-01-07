package com.roombooking.app.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    private String name;
    private String description;
    private int cost;
    private int floorNo;
    private int[] facilities;

    @ManyToOne(fetch = FetchType.LAZY)
    private Floor floor;

    @OneToMany(mappedBy = "room")
    private List<BookRecord> bookRecords;

    private String[] imagePaths;
}
