package com.roombooking.app.service;

import com.roombooking.app.model.Facility;
import com.roombooking.app.model.Room;
import com.roombooking.app.repo.FacilityRepo;
import com.roombooking.app.repo.RoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FacilityService {

    @Autowired
    private FacilityRepo repo;

    @Autowired
    private RoomRepo roomRepo;

    public Set<Facility> handleFacilities(String facilitiesJson, Room room) {
        // a list of facilities (1s and 0s)
        // it relates to static field in Facility class
        // if 1, the corresponding facility is available
        // and if 0, then not available
        String[] facilitiesOnesAndZeros = facilitiesJson.
                replace("[", "")
                .replace("]", "")
                .split(",");

        Set<Facility> facilities = new HashSet<>(); // a list of facility objects

        for (int i = 0; i < facilitiesOnesAndZeros.length; i++) {
            boolean ifFacilityAvailable = Integer.parseInt(facilitiesOnesAndZeros[i]) == 1;
            if (!ifFacilityAvailable) {
                continue;
            }
            Facility facilObj;

            String facilityStr = Facility.facilities[i];

            boolean exist = repo.existsFacilitiesByName(facilityStr);

            if (exist) {
                facilObj = repo.findByName(facilityStr);
                facilObj.getRooms().add(room);
                facilities.add(facilObj);
            }
            else {
                facilObj = new Facility();
                facilObj.setName(facilityStr);
                facilObj.setRooms(new HashSet<>());
                facilObj.getRooms().add(room);

                facilities.add(facilObj);
            }
        }

        return facilities;
    }

    public Set<Facility> getFacilitiesFromJsonString(String facilitiesStringified, Room room) {

        // List of facilities but in String format (just their names in String)
        Set<String> facilitiesString = Arrays.stream(facilitiesStringified   // facilitiesStringified look like this ["Kettle","Minibar","Wi-Fi","Air Conditioning"]
                        .replace("[", "")
                        .replace("]", "")
                        .split(","))
                .map((f) -> f.replace("\"", ""))
                .collect(Collectors.toSet());

        Set<Facility> facilities = new HashSet<>();

        for (String facilityString : facilitiesString) {
            if (facilityString.equals("")) continue;
            boolean exist = repo.existsFacilitiesByName(facilityString);
            Facility facility;

            if (exist) {
                facility = repo.findByName(facilityString);
                facility.getRooms().remove(
                        roomRepo.
                                findById(room.getId())
                                .orElseThrow(() -> new NullPointerException("Room not found"))
                );
                facility.getRooms().add(room);
                facilities.add(facility);
            }
            else {
                facility = new Facility();
                facility.setName(facilityString);
                facility.setRooms(new HashSet<>());
                facility.getRooms().add(room);

                facilities.add(facility);
            }
        }

        return facilities;
    }
}
