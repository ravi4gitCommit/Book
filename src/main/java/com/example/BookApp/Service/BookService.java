
package com.example.BookApp.Service;

import com.example.BookApp.Entity.Book;
import com.example.BookApp.Repo.BookRepo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer containing the business logic for book management.
 */
@Service
public class BookService {

    private final BookRepo bookRepo;

    // Constructor injection of the Book repository.
    public BookService(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    // Create and save a new book.
    public Book addBook(Book book) {

        // Ignore any ID supplied by the client during creation.
        book.setId(null);

        return bookRepo.save(book);
    }

    // Retrieve all books.
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    // Retrieve one book by its ID.
    public Book getBookById(Integer id) {

        return bookRepo.findById(id)
                .orElseThrow(() ->
                        new java.util.NoSuchElementException(
                                "Book not found with ID: " + id));
    }

    // Search books by title.
    public List<Book> searchBooksByTitle(String title) {
        return bookRepo.findByTitleContainingIgnoreCase(title);
    }

    // Search books by author.
    public List<Book> searchBooksByAuthor(String author) {
        return bookRepo.findByAuthorContainingIgnoreCase(author);
    }

    // Search books by genre.
    public List<Book> searchBooksByGenre(String genre) {
        return bookRepo.findByGenreContainingIgnoreCase(genre);
    }

    // Update an existing book using its ID.
    public Book updateBook(Integer id, Book updatedBook) {

        // Check whether the requested book exists.
        Book existingBook = getBookById(id);

        // Update only the editable fields.
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setGenre(updatedBook.getGenre());

        return bookRepo.save(existingBook);
    }

    // Delete a book using its ID.
    public void deleteBook(Integer id) {

        // Check existence before deletion.
        Book existingBook = getBookById(id);

        bookRepo.delete(existingBook);
    }
}
