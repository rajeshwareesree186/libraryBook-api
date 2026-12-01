
package com.example.demo;

import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1, "Java", "James Gosling", 500));
        books.add(new Book(2, "Python", "Guido", 400));
        books.add(new Book(3, "Spring Boot", "Craig Walls", 600));
    }

    // GET - Display all books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // GET - Search book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {

        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // GET - Search by author
    @GetMapping("/search")
    public List<Book> searchByAuthor(@RequestParam String author) {

        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    // POST - Add new book
    @PostMapping
    public String addBook(@RequestBody Book book) {

        books.add(book);
        return "Book added successfully";
    }

    // PUT - Update book
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id,
                             @RequestBody Book newBook) {

        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newBook.getTitle());
                b.setAuthor(newBook.getAuthor());
                b.setPrice(newBook.getPrice());

                return "Book updated successfully";
            }
        }

        return "Book not found";
    }

    // DELETE - Delete book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        boolean removed = books.removeIf(b -> b.getId() == id);

        if (removed) {
            return "Book deleted successfully";
        }

        return "Book not found";
    }
}