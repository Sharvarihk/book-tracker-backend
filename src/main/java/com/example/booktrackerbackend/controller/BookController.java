package com.example.booktrackerbackend.controller;

import com.example.booktrackerbackend.dto.BookRequest;
import com.example.booktrackerbackend.entity.Book;
import com.example.booktrackerbackend.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.booktrackerbackend.service.GoogleBooksService;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:5173")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody BookRequest request) {
        return ResponseEntity.ok(bookService.addManualBook(request));
    }

    @Autowired
    private GoogleBooksService googleBooksService;

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam String q) {
        return ResponseEntity.ok(googleBooksService.search(q));
    }
}