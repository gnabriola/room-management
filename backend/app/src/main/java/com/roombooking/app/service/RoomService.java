package com.roombooking.app.service;

import com.roombooking.app.dto.RoomDTO;
import com.roombooking.app.model.*;
import com.roombooking.app.repo.RoomRepo;
import com.roombooking.app.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoomService {

    @Autowired
    private RoomRepo roomRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private FacilityService facilityService;

    public ResponseEntity<String> addRoom(String name,
                                          int capacity,
                                          String description,
                                          int cost,
                                          int floorNo,
                                          String facilitiesJson,
                                          MultipartFile imageFile) {
        Set<Facility> facilitySet;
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

            facilitySet = facilityService.handleFacilities(facilitiesJson, roomToSave);
            roomToSave.setFacilities(facilitySet);

            roomRepo.save(roomToSave);

            System.out.println("Room saved");
            return ResponseEntity.ok("Room and Image saved at: " + filePath.toString());

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Could not save image: " + e.getMessage());
        }
    }

    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        try {
            List<RoomDTO> rooms = roomRepo.findAll()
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

    public ResponseEntity<String> bookRoom(int roomId, String username) {

        try {
            Room room = roomRepo.findById(roomId)
                    .orElseThrow(() -> new NullPointerException("Room not found"));
            User user = userRepo.findByUsername(username)
                    .orElseThrow(() -> new NullPointerException("User not found"));

            BookRecord bookRecord = new BookRecord();

            bookRecord.setStatus(BookStatus.BOOKED);
            bookRecord.setBookDate(LocalDateTime.now());
            bookRecord.setDueDate(LocalDateTime.now().plusMonths(9));

            bookRecord.setGuests(new ArrayList<StudentProfile>());
            bookRecord.getGuests().add(user.getStudentProfile());

            bookRecord.setRoom(room);

            bookRecord.setFeedbacks(new ArrayList<Feedback>());

            user.getStudentProfile().getBookRecords().add(bookRecord);
            room.getBookRecords().add(bookRecord);

            room.setAvailable(false);

            userRepo.save(user);
            roomRepo.save(room);

            return ResponseEntity.ok("Room booked successfully by user " + username);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Error while booking room: " + e.getMessage());
        }
    }

    public ResponseEntity<RoomDTO> getRoomById(int id) {
        try {
            Room room = roomRepo.findById(id).orElseThrow(() -> new NullPointerException("Room not found"));
            RoomDTO roomDTO = new RoomDTO(room);

            return ResponseEntity.ok(roomDTO);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body(new RoomDTO());
        }
    }

    public ResponseEntity<String> updateRoomById(RoomDTO roomDTO, String facilities) {
        try {
            Room room = roomRepo.findById(roomDTO.getId())
                    .orElseThrow(() -> new NullPointerException("Room not found"));
            System.out.println(roomDTO);
            System.out.println(facilities);

            room.setName(roomDTO.getName());
            room.setDescription(roomDTO.getDescription());
            room.setCost(roomDTO.getCost());
            room.setFloorNo(roomDTO.getFloorNo());
            room.setCapacity(roomDTO.getCapacity());

            room.getFacilities().forEach((f) -> {
                f.getRooms().remove(room);
            });

            Set<Facility> facilityObjects = facilityService.getFacilitiesFromJsonString(facilities, room);
            room.setFacilities(facilityObjects);

            roomRepo.save(room);

            return ResponseEntity.ok("Room successfully updated");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Error while updating the room: " + e.getMessage());
        }
    }

    public ResponseEntity<String> deleteRoom(int roomId) {
        try {
            Room room = roomRepo.findById(roomId)
                    .orElseThrow(() -> new NullPointerException("Room not found"));

            room.getFacilities().forEach(f -> f.getRooms().remove(room));
            //room.getBookRecords().forEach(b -> b.setRoom(null));

            roomRepo.delete(room);

            return ResponseEntity.ok("Room successfully deleted!");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Error while deleting the room: " + e.getMessage());
        }
    }
}
