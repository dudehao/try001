package com.library.entity;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Data
@Entity
@Table(name = "borrower")
public class Borrower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String borrowerNumber;
    
    private String name;
    
    private String applyType;
    
    private Double deposit;
    
    private Integer borrowLimit;
    
    private String contactInfo;
    
    private Date applyTime;
    
    private String status;
    
    @OneToMany(mappedBy = "borrower", cascade = CascadeType.ALL)
    private List<BorrowRecord> borrowRecords;
}