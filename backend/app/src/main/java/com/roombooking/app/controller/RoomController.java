package com.roombooking.app.controller;

import com.roombooking.app.dto.BookDTO;
import com.roombooking.app.dto.RoomDTO;
import com.roombooking.app.model.Room;
import com.roombooking.app.service.RoomService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class RoomController {

    @Autowired
    private RoomService service;

    @Tag(name = "addRoom", description = "Add new room to server")
    @PreAuthorize("hasRole('ADMIN')")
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

    @Tag(name = "getAllRooms", description = "get all possible rooms from database")
    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping("/rooms")
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        return service.getAllRooms();
    }

    @Tag(name = "bookRoom", description = "make a room booking")
    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/book/room")
    public ResponseEntity<String> bookRoom(@RequestBody BookDTO bookDTO, Authentication authentication) {
        return service.bookRoom(bookDTO.getRoomId(), authentication.getName());
    }

    @Tag(name = "getRoomById", description = "get room by id")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/room")
    public ResponseEntity<RoomDTO> getRoomById(@RequestParam("id") int id) {
        return service.getRoomById(id);
    }

    @Tag(name = "updateRoomById", description = "update room by id")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/room")
    public ResponseEntity<String> updateRoomById(@RequestBody RoomDTO roomDTO, @RequestParam("facilities") String facilities) {
        return service.updateRoomById(roomDTO, facilities);
    }

    @Tag(name = "deleteRoom", description = "delete room by id")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/room")
    public ResponseEntity<String> deleteRoom(@RequestParam("roomId") int roomId) {
        return service.deleteRoom(roomId);
    }

}
