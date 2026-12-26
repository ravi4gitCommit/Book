
package com.example.BookApp.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entity class representing a book in the database.
 */
@Entity
@Table(name = "books")
public class Book {

    // Unique primary key generated automatically by the database.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Book title is mandatory and limited to 150 characters.
    @NotBlank(message = "Book title is required")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    @Column(nullable = false, length = 150)
    private String title;

    // Author name is mandatory.
    @NotBlank(message = "Author name is required")
    @Size(max = 100, message = "Author name cannot exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String author;

    // Genre is mandatory.
    @NotBlank(message = "Book genre is required")
    @Size(max = 50, message = "Genre cannot exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String genre;

    // Default constructor required by JPA.
    public Book() {
    }

    // Constructor for creating a book without specifying its ID.
    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    // Constructor for creating a book with all fields.
    public Book(Integer id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    // Getters and setters.

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
