package com.roombooking.app.dto;

import com.roombooking.app.model.Facility;
import com.roombooking.app.model.Room;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
public class RoomDTO {
    private int id;
    private String name;
    private int capacity;
    private String description;
    private int cost;
    private int floorNo;
    private boolean isAvailable;
    private List<String> facilityNames;

    public RoomDTO(Room room) {
        this.id = room.getId();
        this.name = room.getName();
        this.capacity = room.getCapacity();
        this.description = room.getDescription();
        this.cost = room.getCost();
        this.floorNo = room.getFloorNo();
        this.isAvailable = room.isAvailable();
        this.facilityNames = room.getFacilities().stream()
                .map(Facility::getName)
                .collect(Collectors.toList());
    }
}
