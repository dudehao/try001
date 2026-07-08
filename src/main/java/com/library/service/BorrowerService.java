package com.library.service;

import com.library.entity.Borrower;
import com.library.entity.BorrowRecord;
import com.library.repository.BorrowerRepository;
import com.library.repository.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowerService {
    @Autowired
    private BorrowerRepository borrowerRepository;
    
    @Autowired
    private BorrowRecordRepository borrowRecordRepository;
    
    public List<Borrower> getAllBorrowers() {
        return borrowerRepository.findAll();
    }
    
    public Borrower getBorrowerById(Long id) {
        return borrowerRepository.findById(id).orElse(null);
    }
    
    public Borrower getBorrowerByBorrowerNumber(String borrowerNumber) {
        return borrowerRepository.findByBorrowerNumber(borrowerNumber);
    }
    
    public List<Borrower> getBorrowersByName(String name) {
        return borrowerRepository.findByName(name);
    }
    
    public Borrower addBorrower(Borrower borrower) {
        return borrowerRepository.save(borrower);
    }
    
    public Borrower updateBorrower(Long id, Borrower borrower) {
        Borrower existingBorrower = borrowerRepository.findById(id).orElse(null);
        if (existingBorrower != null) {
            borrower.setId(id);
            return borrowerRepository.save(borrower);
        }
        return null;
    }
    
    public boolean deleteBorrower(Long id) {
        if (borrowerRepository.existsById(id)) {
            borrowerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<BorrowRecord> getBorrowRecordsByBorrowerId(Long borrowerId) {
        return borrowRecordRepository.findByBorrowerId(borrowerId);
    }
}