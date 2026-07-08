package com.library.service;

import com.library.entity.Book;
import com.library.entity.Borrower;
import com.library.entity.BorrowRecord;
import com.library.repository.BookRepository;
import com.library.repository.BorrowerRepository;
import com.library.repository.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class BorrowService {
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private BorrowerRepository borrowerRepository;
    
    @Autowired
    private BorrowRecordRepository borrowRecordRepository;
    
    public BorrowRecord borrowBook(String bookNumber, String borrowerNumber) {
        Book book = bookRepository.findByBookNumber(bookNumber);
        Borrower borrower = borrowerRepository.findByBorrowerNumber(borrowerNumber);
        
        if (book == null || borrower == null) {
            return null;
        }
        
        if (!"available".equals(book.getStatus())) {
            return null;
        }
        
        List<BorrowRecord> currentBorrows = borrowRecordRepository.findByBorrowerId(borrower.getId());
        long activeBorrows = currentBorrows.stream().filter(r -> "borrowed".equals(r.getStatus())).count();
        if (activeBorrows >= borrower.getBorrowLimit()) {
            return null;
        }
        
        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setBorrower(borrower);
        record.setBorrowTime(new Date());
        
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.DAY_OF_MONTH, 30);
        record.setDueTime(calendar.getTime());
        
        record.setStatus("borrowed");
        
        book.setStatus("borrowed");
        book.setBorrowerId(borrower.getId());
        book.setBorrowTime(new Date());
        bookRepository.save(book);
        
        return borrowRecordRepository.save(record);
    }
    
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId).orElse(null);
        if (record == null || !"borrowed".equals(record.getStatus())) {
            return null;
        }
        
        record.setReturnTime(new Date());
        record.setStatus("returned");
        
        Book book = record.getBook();
        book.setStatus("available");
        book.setBorrowerId(null);
        book.setBorrowTime(null);
        bookRepository.save(book);
        
        return borrowRecordRepository.save(record);
    }
    
    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowRecordRepository.findAll();
    }
    
    public List<BorrowRecord> getBorrowRecordsByStatus(String status) {
        return borrowRecordRepository.findByStatus(status);
    }
}