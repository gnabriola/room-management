package com.roombooking.app.controller;

import com.roombooking.app.dto.BookRecordDTO;
import com.roombooking.app.service.BookRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bookRecord")
public class BookRecordController {

    @Autowired
    private BookRecordService bookRecordService;

    @GetMapping("/getAllOfUser")
    public ResponseEntity<List<BookRecordDTO>> getAllBookRecordsByUser(Authentication authentication) {
        String username = authentication.getName();

        return bookRecordService.getAllBookRecordsOfUser(username);
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/finishBooking")
    public ResponseEntity<String> finishBooking(Authentication authentication) {
        return bookRecordService.finishBooking(authentication.getName());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/getAll")
    public ResponseEntity<List<BookRecordDTO>> getAllBookRecords() {
        return bookRecordService.getAllBookRecords();
    }

}
