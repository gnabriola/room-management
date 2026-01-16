package com.roombooking.app.service;

import com.roombooking.app.model.Room;
import com.roombooking.app.repo.RoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class RoomService {

    @Autowired
    private RoomRepo repo;

    public ResponseEntity<String> addRoom(String name,
                                          String description,
                                          int cost,
                                          int floorNo,
                                          String facilitiesJson,
                                          MultipartFile imageFile) {
        try {
            // 1. Define where to save the file on your computer
            String uploadDir = "/home/bogdan/Desktop/term_paper/roombooking/backend/app/uploads/rooms/"; // Or "/Users/name/uploads/" on Mac/Linux
            File directory = new File(uploadDir);
            if (!directory.exists()) directory.mkdirs(); // Create folder if it doesn't exist

            // 2. Generate a unique filename
            String fileName = "room_" + name;
            Path filePath = Paths.get(uploadDir + fileName);

            // 3. Save the file to your hard drive
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            //repo.save(new Room(name, description, cost, floorNo, facilitiesJson, fileName));

            return ResponseEntity.ok("Room and Image saved at: " + filePath.toString());

        } catch (IOException e) {
            return ResponseEntity.status(500).body("Could not save image: " + e.getMessage());
        }
    }

}
