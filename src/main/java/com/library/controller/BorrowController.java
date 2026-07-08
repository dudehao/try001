package com.library.controller;

import com.library.entity.BorrowRecord;
import com.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrow")
@CrossOrigin(origins = "*")
public class BorrowController {
    @Autowired
    private BorrowService borrowService;
    
    @PostMapping
    public ResponseEntity<BorrowRecord> borrowBook(@RequestBody Map<String, String> request) {
        String bookNumber = request.get("bookNumber");
        String borrowerNumber = request.get("borrowerNumber");
        BorrowRecord record = borrowService.borrowBook(bookNumber, borrowerNumber);
        return record != null ? ResponseEntity.ok(record) : ResponseEntity.badRequest().build();
    }
    
    @PostMapping("/return/{recordId}")
    public ResponseEntity<BorrowRecord> returnBook(@PathVariable Long recordId) {
        BorrowRecord record = borrowService.returnBook(recordId);
        return record != null ? ResponseEntity.ok(record) : ResponseEntity.badRequest().build();
    }
    
    @GetMapping
    public ResponseEntity<List<BorrowRecord>> getAllBorrowRecords() {
        return ResponseEntity.ok(borrowService.getAllBorrowRecords());
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<BorrowRecord>> getBorrowRecordsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(borrowService.getBorrowRecordsByStatus(status));
    }
}