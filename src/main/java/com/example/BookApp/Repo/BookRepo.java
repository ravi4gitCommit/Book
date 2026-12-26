
package com.example.BookApp.Repo;

import com.example.BookApp.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository layer for database operations on Book entities.
 * JpaRepository provides built-in CRUD operations.
 */
public interface BookRepo extends JpaRepository<Book, Integer> {

    // Search books by title (case-insensitive, partial match).
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search books by author (case-insensitive, partial match).
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Search books by genre (case-insensitive, partial match).
    List<Book> findByGenreContainingIgnoreCase(String genre);
}
