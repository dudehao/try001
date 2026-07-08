package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByCategory(String category);
    List<Book> findByStatus(String status);
    List<Book> findByBorrowerId(Long borrowerId);
    Book findByBookNumber(String bookNumber);
    
    @Query("SELECT b FROM Book b WHERE b.name LIKE %:keyword% OR b.bookNumber LIKE %:keyword%")
    List<Book> searchByKeyword(@Param("keyword") String keyword);
}