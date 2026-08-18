package com.example.booktrackerbackend.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class UserBookResponse {
    private Long id;
    private Long bookId;
    private String title;
    private String author;
    private String genre;
    private Integer totalPages;
    private String coverImageUrl;
    private String status;
    private Integer currentPage;
    private Integer rating;
    private String notes;
    private LocalDate dateStarted;
    private LocalDate dateFinished;
}