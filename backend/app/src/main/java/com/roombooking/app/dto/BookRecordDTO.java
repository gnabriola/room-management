package com.roombooking.app.dto;

import com.roombooking.app.model.BookStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Setter
@Getter
public class BookRecordDTO {

    private int id;

    private BookStatus status;

    private LocalDateTime bookDate;
    private LocalDateTime dueDate;

    private List<StudentDTO> guests;

    private RoomDTO room;

    private List<FeedbackDTO> feedbacks;
}
