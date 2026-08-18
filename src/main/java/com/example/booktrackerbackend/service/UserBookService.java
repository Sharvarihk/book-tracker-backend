package com.example.booktrackerbackend.service;

import com.example.booktrackerbackend.dto.*;
import com.example.booktrackerbackend.entity.*;
import com.example.booktrackerbackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserBookService {

    @Autowired
    private UserBookRepository userBookRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    public UserBookResponse addBookToShelf(String userEmail, UserBookRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        UserBook userBook = new UserBook();
        userBook.setUser(user);
        userBook.setBook(book);
        userBook.setStatus(ReadingStatus.valueOf(request.getStatus()));

        if (userBook.getStatus() == ReadingStatus.READING) {
            userBook.setDateStarted(LocalDate.now());
        }

        UserBook saved = userBookRepository.save(userBook);
        return toResponse(saved);
    }

    public List<UserBookResponse> getMyBooks(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return userBookRepository.findByUser(user)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UserBookResponse updateUserBook(String userEmail, Long userBookId, UserBookUpdateRequest request) {
        UserBook userBook = userBookRepository.findById(userBookId)
                .orElseThrow(() -> new RuntimeException("Entry not found"));

        if (!userBook.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("Not authorized to update this entry");
        }

        if (request.getStatus() != null) {
            ReadingStatus newStatus = ReadingStatus.valueOf(request.getStatus());
            userBook.setStatus(newStatus);
            if (newStatus == ReadingStatus.FINISHED && userBook.getDateFinished() == null) {
                userBook.setDateFinished(LocalDate.now());
            }
            if (newStatus == ReadingStatus.READING && userBook.getDateStarted() == null) {
                userBook.setDateStarted(LocalDate.now());
            }
        }
        if (request.getCurrentPage() != null) userBook.setCurrentPage(request.getCurrentPage());
        if (request.getRating() != null) userBook.setRating(request.getRating());
        if (request.getNotes() != null) userBook.setNotes(request.getNotes());

        UserBook saved = userBookRepository.save(userBook);
        return toResponse(saved);
    }

    public void deleteUserBook(String userEmail, Long userBookId) {
        UserBook userBook = userBookRepository.findById(userBookId)
                .orElseThrow(() -> new RuntimeException("Entry not found"));

        if (!userBook.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("Not authorized to delete this entry");
        }

        userBookRepository.delete(userBook);
    }

    private UserBookResponse toResponse(UserBook ub) {
        Book b = ub.getBook();
        return new UserBookResponse(
                ub.getId(), b.getId(), b.getTitle(), b.getAuthor(), b.getGenre(),
                b.getTotalPages(), b.getCoverImageUrl(),
                ub.getStatus().name(), ub.getCurrentPage(), ub.getRating(),
                ub.getNotes(), ub.getDateStarted(), ub.getDateFinished()
        );
    }
}