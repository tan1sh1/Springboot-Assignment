package com.example.bookmanagement.service;

import com.example.bookmanagement.model.Book;

import org.springframework.stereotype.Service;

import java.util.ArrayList;

import java.util.List;

import java.util.Optional;

import java.util.stream.Collectors;

@Service

public class BookService {

    private static List<Book> books = new ArrayList<>();

    private static int idCounter = 1;

    // Add a book

    public Book addBook(Book book) {

        book.setId(idCounter++);

        books.add(book);

        return book;

    }

    // Get all books

    public List<Book> getAllBooks() {

        return books;

    }

    // Get book by ID

    public Optional<Book> getBookById(int id) {

        return books.stream().filter(b -> b.getId() == id).findFirst();

    }

    // Update book

    public Optional<Book> updateBook(int id, Book newBook) {

        return getBookById(id).map(existingBook -> {

            existingBook.setTitle(newBook.getTitle());

            existingBook.setAuthor(newBook.getAuthor());

            existingBook.setPrice(newBook.getPrice());

            return existingBook;

        });

    }

    // Delete book

    public boolean deleteBook(int id) {

        return books.removeIf(b -> b.getId() == id);

    }

    // Get books by author

    public List<Book> getBooksByAuthor(String author) {

        return books.stream()

                .filter(b -> b.getAuthor().equalsIgnoreCase(author))

                .collect(Collectors.toList());

    }

    // Get books cheaper than price

    public List<Book> getBooksCheaperThan(double price) {

        return books.stream()

                .filter(b -> b.getPrice() < price)

                .collect(Collectors.toList());

    }

    // Bonus: total books

    public int getTotalBooks() {

        return books.size();

    }

    // Bonus: most expensive book

    public Optional<Book> getMostExpensiveBook() {

        return books.stream().max((b1, b2) -> Double.compare(b1.getPrice(), b2.getPrice()));

    }

}
