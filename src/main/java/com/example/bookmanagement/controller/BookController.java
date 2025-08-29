package com.example.bookmanagement.controller;

import com.example.bookmanagement.model.Book;

import com.example.bookmanagement.service.BookService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.Optional;

@RestController

@RequestMapping("/books")

public class BookController {

    @Autowired

    private BookService bookService;

    @PostMapping

    public Book addBook(@RequestBody Book book) {

        return bookService.addBook(book);

    }

    @GetMapping

    public List<Book> getAllBooks() {

        return bookService.getAllBooks();

    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable int id, @RequestBody Book book) {
        return bookService.updateBook(id, book)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")

    public String deleteBook(@PathVariable int id) {

        return bookService.deleteBook(id) ? "Book deleted" : "Book not found";

    }

    @GetMapping("/search")

    public List<Book> getBooksByAuthor(@RequestParam String author) {

        return bookService.getBooksByAuthor(author);

    }

    @GetMapping("/filter")

    public List<Book> getBooksCheaperThan(@RequestParam double price) {

        return bookService.getBooksCheaperThan(price);

    }

    // Bonus

    @GetMapping("/count")

    public int getTotalBooks() {

        return bookService.getTotalBooks();

    }

    @GetMapping("/most-expensive")

    public Optional<Book> getMostExpensiveBook() {

        return bookService.getMostExpensiveBook();

    }

}
