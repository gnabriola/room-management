package com.roombooking.app.repo;

import com.roombooking.app.model.Facility;
import com.roombooking.app.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacilityRepo extends JpaRepository<Facility, Integer> {
    boolean existsFacilitiesByName(String name);
    Facility findByName(String name);
}
