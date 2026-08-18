package com.example.booktrackerbackend.service;

import com.example.booktrackerbackend.dto.BookRequest;
import com.example.booktrackerbackend.entity.Book;
import com.example.booktrackerbackend.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book addManualBook(BookRequest request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setTotalPages(request.getTotalPages());
        book.setCoverImageUrl(request.getCoverImageUrl());
        return bookRepository.save(book);
    }
}