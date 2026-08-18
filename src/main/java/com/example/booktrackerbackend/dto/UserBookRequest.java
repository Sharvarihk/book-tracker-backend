package com.example.booktrackerbackend.dto;

import lombok.Data;

@Data
public class UserBookRequest {
    private Long bookId;
    private String status; // "WANT_TO_READ", "READING", "FINISHED"
}