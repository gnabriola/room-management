package com.roombooking.app.controller;

import com.roombooking.app.dto.RoomDTO;
import com.roombooking.app.model.Room;
import com.roombooking.app.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping("/room")
    public ResponseEntity<String> addRoom(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("capacity") int capacity,
            @RequestParam("cost") int cost,
            @RequestParam("floorNo") int floorNo,
            @RequestParam("facilities") String facilitiesJson,
            @RequestParam("image") MultipartFile imageFile) {

        return service.addRoom(name, capacity, description, cost, floorNo, facilitiesJson, imageFile);
    }


    @GetMapping("/rooms")
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        return service.getAllRooms();
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello, User!";
    }

    @GetMapping("/hello/admin")
    public String helloAdmin() {
        return "Hello, Admin!";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome!";
    }


}
