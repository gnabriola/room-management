package com.roombooking.app.controller;

import com.roombooking.app.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@RestController
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping("/room")
    public ResponseEntity<String> addRoom(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("cost") int cost,
            @RequestParam("floorNo") int floorNo,
            @RequestParam("facilities") String facilitiesJson,
            @RequestParam("image") MultipartFile imageFile) {

        return service.addRoom(name, description, cost, floorNo, facilitiesJson, imageFile);
    }

}
