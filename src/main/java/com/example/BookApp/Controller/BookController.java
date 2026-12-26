
package com.example.BookApp.Controller;

import com.example.BookApp.Entity.Book;
import com.example.BookApp.Service.BookService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for all Book Management APIs.
 *
 * Base URL: /book/v1
 */
@RestController
@RequestMapping("/book/v1")

// Allow requests from common local frontend development servers.
@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://localhost:3000"
})
public class BookController {

    private final BookService bookService;

    // Constructor injection of the service layer.
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // CREATE: Add a new book.
    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(
            @Valid @RequestBody Book book) {

        Book savedBook = bookService.addBook(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedBook);
    }

    // READ: Retrieve all books.
    @GetMapping("/getAllBooks")
    public ResponseEntity<List<Book>> getAllBooks() {

        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // READ: Retrieve a book by its ID.
    @GetMapping("/getBook/{id}")
    public ResponseEntity<Book> getBookById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // SEARCH: Find books by title.
    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchByTitle(
            @RequestParam String title) {

        return ResponseEntity.ok(
                bookService.searchBooksByTitle(title));
    }

    // SEARCH: Find books by author.
    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchByAuthor(
            @RequestParam String author) {

        return ResponseEntity.ok(
                bookService.searchBooksByAuthor(author));
    }

    // SEARCH: Find books by genre.
    @GetMapping("/search/genre")
    public ResponseEntity<List<Book>> searchByGenre(
            @RequestParam String genre) {

        return ResponseEntity.ok(
                bookService.searchBooksByGenre(genre));
    }

    // UPDATE: Update an existing book.
    @PutMapping("/updateBook/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Integer id,
            @Valid @RequestBody Book book) {

        Book updatedBook = bookService.updateBook(id, book);

        return ResponseEntity.ok(updatedBook);
    }

    // DELETE: Delete a book by its ID.
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Integer id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
}
