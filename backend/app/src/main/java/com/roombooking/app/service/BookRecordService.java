package com.roombooking.app.service;

import com.roombooking.app.dto.BookRecordDTO;
import com.roombooking.app.dto.RoomDTO;
import com.roombooking.app.model.BookRecord;
import com.roombooking.app.model.BookStatus;
import com.roombooking.app.model.User;
import com.roombooking.app.repo.BookRecordRepo;
import com.roombooking.app.repo.UserRepo;
import lombok.Getter;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookRecordService {

    @Autowired
    private BookRecordRepo bookRecordRepo;

    @Autowired
    private UserRepo userRepo;

    public ResponseEntity<List<BookRecordDTO>> getAllBookRecordsOfUser(String username) {
        try {
            User user = userRepo.findByUsername(username).orElseThrow(() -> new NullPointerException("Username not found while looking for bookrecords"));
            if (user.getStudentProfile() == null) throw new NullPointerException("User must be admin or something else. StudentProfile not found");
            List<BookRecord> bookRecords = user.getStudentProfile().getBookRecords();

            List<BookRecordDTO> bookRecordsReturned = new ArrayList<>();

            for (BookRecord bookRecord : bookRecords) {
                BookRecordDTO bookRecordDTO = new BookRecordDTO();

                RoomDTO roomDTO = new RoomDTO();
                roomDTO.setName(bookRecord.getRoom().getName());
                roomDTO.setAvailable(bookRecord.getRoom().isAvailable());

                bookRecordDTO.setId(bookRecord.getId());
                bookRecordDTO.setBookDate(bookRecord.getBookDate());
                bookRecordDTO.setDueDate(bookRecord.getDueDate());
                bookRecordDTO.setStatus(bookRecord.getStatus());

                bookRecordDTO.setRoom(roomDTO);

                bookRecordsReturned.add(bookRecordDTO);
            }

            return ResponseEntity.ok(bookRecordsReturned);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body(new ArrayList<>());
        }


    }

    public ResponseEntity<String> finishBooking(String username) {
        try {
            User user = userRepo.findByUsername(username).orElseThrow(() -> new NullPointerException("User not found"));
            if (user.getStudentProfile() == null) {
                throw new NullPointerException("No student profile found");
            }

            List<BookRecord> bookRecords = user.getStudentProfile().getBookRecords();
            for (BookRecord bookRecord : bookRecords) {
                if(bookRecord.getStatus().equals(BookStatus.BOOKED)) {
                    bookRecord.setStatus(BookStatus.COMPLETED);
                    bookRecord.getRoom().setAvailable(true);
                }
            }
            userRepo.save(user);

            return ResponseEntity.ok("Booking is successfully over");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Error when finishing booking: " + e.getMessage());
        }
    }

    public ResponseEntity<List<BookRecordDTO>> getAllBookRecords() {
        try {
            List<BookRecord> bookRecords = bookRecordRepo.findAll();

            List<BookRecordDTO> bookRecordsReturned = new ArrayList<>();

            for (BookRecord bookRecord : bookRecords) {
                BookRecordDTO bookRecordDTO = getBookRecordDTO(bookRecord);

                bookRecordsReturned.add(bookRecordDTO);
            }

            return ResponseEntity.ok(bookRecordsReturned);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body(new ArrayList<>());
        }


    }

    private static @NonNull BookRecordDTO getBookRecordDTO(BookRecord bookRecord) {
        BookRecordDTO bookRecordDTO = new BookRecordDTO() {
            private String userFullname = bookRecord.getGuests().get(0).getUser().getFullName();

            public String getUserFullname() {
                return userFullname;
            }
        };

        RoomDTO roomDTO = new RoomDTO();
        roomDTO.setName(bookRecord.getRoom().getName());
        roomDTO.setAvailable(bookRecord.getRoom().isAvailable());

        bookRecordDTO.setId(bookRecord.getId());
        bookRecordDTO.setBookDate(bookRecord.getBookDate());
        bookRecordDTO.setDueDate(bookRecord.getDueDate());
        bookRecordDTO.setStatus(bookRecord.getStatus());

        bookRecordDTO.setRoom(roomDTO);
        return bookRecordDTO;
    }

}
