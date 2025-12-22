package com.paul.smartdoc.smartdoc.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Document {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
       private Long id;
       private String fileName;
       @Column(columnDefinition = "TEXT")
       private String content;
       @Column(columnDefinition = "TEXT")
       private String Summary;
       private String keywords;
       private LocalDateTime createdAt = LocalDateTime.now();

}
