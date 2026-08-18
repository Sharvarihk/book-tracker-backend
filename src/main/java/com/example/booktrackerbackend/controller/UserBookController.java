package com.example.booktrackerbackend.controller;

import com.example.booktrackerbackend.dto.*;
import com.example.booktrackerbackend.service.UserBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-books")
@CrossOrigin(origins = "http://localhost:5173")
public class UserBookController {

    @Autowired
    private UserBookService userBookService;

    @PostMapping
    public ResponseEntity<?> addToShelf(Authentication auth, @RequestBody UserBookRequest request) {
        try {
            return ResponseEntity.ok(userBookService.addBookToShelf(auth.getName(), request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/me")
    public ResponseEntity<List<UserBookResponse>> getMyBooks(Authentication auth) {
        return ResponseEntity.ok(userBookService.getMyBooks(auth.getName()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> update(Authentication auth, @PathVariable Long id, @RequestBody UserBookUpdateRequest request) {
        try {
            return ResponseEntity.ok(userBookService.updateUserBook(auth.getName(), id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(Authentication auth, @PathVariable Long id) {
        try {
            userBookService.deleteUserBook(auth.getName(), id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}