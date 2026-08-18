package com.example.booktrackerbackend.dto;

import lombok.Data;

@Data
public class BookRequest {
    private String title;
    private String author;
    private String genre;
    private Integer totalPages;
    private String coverImageUrl;
}