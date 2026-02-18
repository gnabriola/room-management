package com.roombooking.app.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class Facility {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;

    private String name;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<Room> rooms;

    @Transient
    public static String[] facilities = {
            "Kettle",
            "Iron Table",
            "Balcony",
            "Minibar",
            "Wi-Fi",
            "Air Conditioning"
    };
}
