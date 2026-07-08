package com.library.controller;

import com.library.entity.Borrower;
import com.library.entity.BorrowRecord;
import com.library.service.BorrowerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
@CrossOrigin(origins = "*")
public class BorrowerController {
    @Autowired
    private BorrowerService borrowerService;
    
    @GetMapping
    public ResponseEntity<List<Borrower>> getAllBorrowers() {
        return ResponseEntity.ok(borrowerService.getAllBorrowers());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Borrower> getBorrowerById(@PathVariable Long id) {
        Borrower borrower = borrowerService.getBorrowerById(id);
        return borrower != null ? ResponseEntity.ok(borrower) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/number/{borrowerNumber}")
    public ResponseEntity<Borrower> getBorrowerByBorrowerNumber(@PathVariable String borrowerNumber) {
        Borrower borrower = borrowerService.getBorrowerByBorrowerNumber(borrowerNumber);
        return borrower != null ? ResponseEntity.ok(borrower) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/{id}/records")
    public ResponseEntity<List<BorrowRecord>> getBorrowRecords(@PathVariable Long id) {
        return ResponseEntity.ok(borrowerService.getBorrowRecordsByBorrowerId(id));
    }
    
    @PostMapping
    public ResponseEntity<Borrower> addBorrower(@RequestBody Borrower borrower) {
        return ResponseEntity.ok(borrowerService.addBorrower(borrower));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Borrower> updateBorrower(@PathVariable Long id, @RequestBody Borrower borrower) {
        Borrower updatedBorrower = borrowerService.updateBorrower(id, borrower);
        return updatedBorrower != null ? ResponseEntity.ok(updatedBorrower) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBorrower(@PathVariable Long id) {
        boolean deleted = borrowerService.deleteBorrower(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}