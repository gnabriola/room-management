package com.roombooking.app.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Setter
@Getter
@NoArgsConstructor
@Table(name = "facility")
public class Facility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    private String name;

    @ManyToMany(mappedBy = "facilities")
    private Set<Room> rooms;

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
