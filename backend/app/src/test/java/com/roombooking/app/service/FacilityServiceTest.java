package com.roombooking.app.service;

import com.roombooking.app.model.Facility;
import com.roombooking.app.model.Room;
import com.roombooking.app.repo.FacilityRepo;
import com.roombooking.app.repo.RoomRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FacilityServiceTest {

    @Mock
    private FacilityRepo facilityRepo;

    @InjectMocks
    FacilityService facilityService;

    @Test
    void assertReturnsFacilities() {
        //---------------------Arrange---------------------
        String[] stringifiesFacilities = {
                "Kettle",
                "Balcony",
                "Minibar"
        };

        List<Facility> facilities = new ArrayList<>();
        IntStream indexes = Arrays.stream(new int[] {0,1,2});
        Iterator<Integer> iter = indexes.iterator();

        List<Room> rooms = getRooms();

        for (String facStr : stringifiesFacilities) {
            Facility facility = new Facility();
            facility.setId(iter.next());
            facility.setName(facStr);
            facility.setRooms(rooms.stream()
                    .filter(room -> rooms.indexOf(room) % 2 == 0)
                    .collect(Collectors.toSet()));

            facilities.add(facility);
        }

        for (String facility : stringifiesFacilities) {
            when(facilityRepo.existsFacilitiesByName(facility))
                    .thenReturn(true);
        }

        for (int i = 0; i < facilities.size(); i++) {
            when(facilityRepo.findByName(stringifiesFacilities[i]))
                    .thenReturn(facilities.get(i));
        }

        //---------------------Act---------------------
        Set<Facility> result = facilityService.handleFacilities("[1,0,1,1,0,0]", rooms.get(2));

        //---------------------Assert---------------------
        assertNotNull(result);
        assertEquals(3, result.size());

        result.forEach(facility -> {
            assertTrue(Arrays.asList("Kettle", "Balcony", "Minibar").contains(facility.getName()));
        });

    }

    List<Room> getRooms() {
        IntStream indexes = Arrays.stream(new int[] {0,1,2});

        ArrayList<Room> rooms = new ArrayList<>();

        indexes.forEach((index) -> {
            Room room = new Room();
            room.setId(index);
            room.setName("room"+index);
            room.setDescription("Description for room"+index);
            rooms.add(room);
        });

        return rooms;

    }

}
