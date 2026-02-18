package com.roombooking.app.service;

import com.roombooking.app.model.Facility;
import com.roombooking.app.model.Room;
import com.roombooking.app.repo.FacilityRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class FacilityService {

    @Autowired
    private FacilityRepo repo;

    public ArrayList<Facility> handleFacilities(String facilitiesJson, Room room) {
        // a list of facilities (1s and 0s)
        // it relates to static field in Facility class
        // if 1, the corresponding facility is available
        // and if 0, then not available
        String[] facilitiesOnesAndZeros = facilitiesJson.
                replace("[", "")
                .replace("]", "")
                .split(",");

        ArrayList<Facility> facilities = new ArrayList<>(); // a list of facility objects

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
                facilObj.setRooms(new ArrayList<>());
                facilObj.getRooms().add(room);

                facilities.add(facilObj);
            }
        }

        return facilities;
    }
}
