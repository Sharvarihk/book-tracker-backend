package com.example.booktrackerbackend.repository;

import com.example.booktrackerbackend.entity.UserBook;
import com.example.booktrackerbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserBookRepository extends JpaRepository<UserBook, Long> {
    List<UserBook> findByUser(User user);
    List<UserBook> findByUserAndStatus(User user, com.example.booktrackerbackend.entity.ReadingStatus status);
}