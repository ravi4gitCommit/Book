# Book Management System

A RESTful Book Management API built using **Java, Spring Boot, Spring Data JPA, and H2 Database**.

This project provides APIs to manage books, including adding, viewing, searching, updating, and deleting book records. It also includes request validation and centralized exception handling.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 4.2.0
- **Build Tool:** Maven
- **Database:** H2 Database
- **ORM:** Spring Data JPA / Hibernate
- **API Testing:** Postman

## Features

- Add a new book
- Retrieve all books
- Retrieve a book by ID
- Search books by title
- Search books by author
- Search books by genre
- Update existing book details
- Delete a book
- Validate incoming request data
- Handle API errors through a global exception handler
- Store data using a file-based H2 database

## Project Structure

```text
Book/
├── src/
│   ├── main/
│   │   ├── java/com/example/BookApp/
│   │   │   ├── Controller/
│   │   │   │   └── BookController.java
│   │   │   ├── Entity/
│   │   │   │   └── Book.java
│   │   │   ├── Exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── Repo/
│   │   │   │   └── BookRepo.java
│   │   │   ├── Service/
│   │   │   │   └── BookService.java
│   │   │   └── BookApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21 or later
- Git
- IntelliJ IDEA (recommended)

### Clone the Repository

```bash
git clone https://github.com/ravi4gitCommit/Book.git
```

Navigate to the project directory:

```bash
cd Book
```

### Run the Application

On macOS / Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## API Endpoints

Base URL:

```text
http://localhost:8080/book/v1
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/addBook` | Add a new book |
| GET | `/getAllBooks` | Get all books |
| GET | `/getBook/{id}` | Get a book by ID |
| GET | `/search/title?title=Java` | Search by title |
| GET | `/search/author?author=James` | Search by author |
| GET | `/search/genre?genre=Programming` | Search by genre |
| PUT | `/updateBook/{id}` | Update a book |
| DELETE | `/deleteBook/{id}` | Delete a book |

### Sample Request — Add Book

**POST** `/book/v1/addBook`

Request Body:

```json
{
  "title": "Java Programming",
  "author": "James Gosling",
  "genre": "Programming"
}
```

### Sample Response

```json
{
  "id": 1,
  "title": "Java Programming",
  "author": "James Gosling",
  "genre": "Programming"
}
```

## Database Configuration

This project uses a file-based H2 database.

Database configuration is maintained in:

```text
src/main/resources/application.properties
```

H2 Console:

```text
http://localhost:8080/h2-console
```

Connection details:

| Property | Value |
|---|---|
| JDBC URL | `jdbc:h2:file:./data/bookdb` |
| Username | `sa` |
| Password | Leave blank |

The database files are stored locally and excluded from Git using `.gitignore`.

## Validation and Exception Handling

The API includes:

- Required-field validation for book details.
- Maximum length validation for title, author, and genre.
- Centralized exception handling using `@RestControllerAdvice`.
- Appropriate HTTP error responses for invalid requests and missing books.

## Testing

The REST APIs have been tested manually using Postman.

Tested operations include:

- Creating and retrieving books
- Searching books by different fields
- Updating and deleting books
- Handling invalid input and missing records
- Verifying saved records in the H2 database

## Author

**Ravi Sharma**

GitHub: [ravi4gitCommit](https://github.com/ravi4gitCommit)

---

A simple REST API project focused on learning Spring Boot, layered architecture, database integration, and backend API development.
