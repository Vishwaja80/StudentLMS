package com.example.studentlms.model;

import jakarta.persistence.*;

@Entity

public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    
    private String fileName;
    
    private Long studentId;
}
