package com.library.repository;

import com.library.entity.Borrower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowerRepository extends JpaRepository<Borrower, Long> {
    Borrower findByBorrowerNumber(String borrowerNumber);
    List<Borrower> findByName(String name);
    List<Borrower> findByStatus(String status);
}