package com.roombooking.app.service;

import com.roombooking.app.dto.RoomDTO;
import com.roombooking.app.model.BookRecord;
import com.roombooking.app.model.Facility;
import com.roombooking.app.model.Room;
import com.roombooking.app.repo.RoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.annotation.JsonAppend;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService {

    @Autowired
    private RoomRepo repo;

    @Autowired
    private FacilityService facilityService;

    public ResponseEntity<String> addRoom(String name,
                                          int capacity,
                                          String description,
                                          int cost,
                                          int floorNo,
                                          String facilitiesJson,
                                          MultipartFile imageFile) {
        List<Facility> facilityList;
        try {
            String uploadDir = "./uploads/rooms/";
            File directory = new File(uploadDir);
            if (!directory.exists()) directory.mkdirs();


            String fileName = name + "." + imageFile.getContentType().split("[///]")[1];
            Path filePath = Paths.get(uploadDir + fileName);


            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            Room roomToSave = new Room();
            roomToSave.setName(name);
            roomToSave.setCapacity(capacity);
            roomToSave.setDescription(description);
            roomToSave.setCost(cost);
            roomToSave.setFloorNo(floorNo);
            roomToSave.setAvailable(true);
            roomToSave.setBookRecords(new ArrayList<BookRecord>());

            facilityList = facilityService.handleFacilities(facilitiesJson, roomToSave);
            roomToSave.setFacilities(facilityList);

            repo.save(roomToSave);

            System.out.println("Room saved");
            return ResponseEntity.ok("Room and Image saved at: " + filePath.toString());

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Could not save image: " + e.getMessage());
        }
    }

    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        try {
            List<RoomDTO> rooms = repo.findAll()
                    .stream()
                    .map(RoomDTO::new)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(rooms);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body(new ArrayList<>());
        }
    }
}
