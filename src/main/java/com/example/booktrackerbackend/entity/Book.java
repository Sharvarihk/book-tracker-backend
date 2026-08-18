package com.example.booktrackerbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String googleBooksId;

    @Column(nullable = false)
    private String title;

    private String author;

    private String genre;

    private Integer totalPages;

    @Column(length = 500)
    private String coverImageUrl;
}