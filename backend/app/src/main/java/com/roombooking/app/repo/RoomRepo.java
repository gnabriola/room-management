package com.roombooking.app.repo;

import com.roombooking.app.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepo extends JpaRepository<Room, Integer> {
    Optional<Room> findById(int id);

//    @Modifying
//    @Query("delete Room r where r.id = ?1")
//    void removeById(int roomId);
}
