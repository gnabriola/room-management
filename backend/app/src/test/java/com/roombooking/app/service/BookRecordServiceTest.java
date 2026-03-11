package com.roombooking.app.service;

import com.roombooking.app.dto.BookRecordDTO;
import com.roombooking.app.model.*;
import com.roombooking.app.repo.BookRecordRepo;
import com.roombooking.app.repo.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookRecordServiceTest {

    @Mock
    private BookRecordRepo bookRecordRepo;

    @Mock
    private UserRepo userRepo;

    @InjectMocks
    BookRecordService bookRecordService;

    @Test
    void assertReturnBookRecordsByUser() {
        // Arrange — define what the mocks return when called
        Room room1 = new Room();
        room1.setName("room1");
        room1.setAvailable(true);

        Room room2 = new Room();
        room2.setName("room2");
        room2.setAvailable(true);

        BookRecord record1 = new BookRecord();
        record1.setBookDate(LocalDateTime.now());
        record1.setDueDate(record1.getBookDate().plusHours(2));
        record1.setId(1);
        record1.setStatus(BookStatus.COMPLETED);
        record1.setRoom(room1);

        BookRecord record2 = new BookRecord();
        record2.setBookDate(LocalDateTime.now());
        record2.setDueDate(record2.getBookDate().plusHours(2));
        record2.setId(2);
        record2.setStatus(BookStatus.COMPLETED);
        record2.setRoom(room2);

        StudentProfile mockStudent = new StudentProfile();
        mockStudent.setBookRecords(Arrays.asList(record1, record2));

        User mockUser = new User.Builder()
                .username("gnabriola")
                .role(Role.STUDENT)
                .studentProfile(mockStudent)
                .build();

        when(userRepo.findByUsername("gnabriola"))
                .thenReturn(Optional.of(mockUser));


        // Act — call your actual service
        List<BookRecordDTO> result = bookRecordService
                .getAllBookRecordsOfUser("gnabriola")
                .getBody();

        // Assert — verify the service behaved correctly
        assertNotNull(result);
        assertEquals(2, result.size());

        /*for (BookRecordDTO brdto: result) {
            System.out.println(brdto.getRoom().getName());
        }*/

        assertEquals("room1", result.get(0).getRoom().getName());
    }
}
