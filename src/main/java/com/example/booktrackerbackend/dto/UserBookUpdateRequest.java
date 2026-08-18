package com.example.booktrackerbackend.dto;

import lombok.Data;

@Data
public class UserBookUpdateRequest {
    private String status;
    private Integer currentPage;
    private Integer rating;
    private String notes;
}