package com.roombooking.app.repo;

import com.roombooking.app.model.BookRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRecordRepo extends JpaRepository<BookRecord, Integer> {
}
