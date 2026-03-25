package com.library.demo.controller;

import com.library.demo.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LibraryController - Spring MVC Web Request Handling Demo
 * Demonstrates: @RestController, @GetMapping, @PostMapping,
 *               @PathVariable, @RequestParam, @RequestBody
 */
@RestController
public class LibraryController {

    // ─── In-memory book storage for Task 9 & 10 ───────────────────────────────
    private List<Book> bookList = new ArrayList<>();

    // ─── Static sample data ────────────────────────────────────────────────────
    private static final List<String> SAMPLE_TITLES = Arrays.asList(
            "The Great Gatsby",
            "To Kill a Mockingbird",
            "1984",
            "Pride and Prejudice",
            "The Catcher in the Rye"
    );

    private static final List<Book> BOOK_CATALOG = Arrays.asList(
            new Book("The Great Gatsby",         "F. Scott Fitzgerald", 299.99, "Classic"),
            new Book("To Kill a Mockingbird",    "Harper Lee",          349.50, "Fiction"),
            new Book("1984",                     "George Orwell",       249.00, "Dystopian"),
            new Book("Pride and Prejudice",      "Jane Austen",         199.99, "Romance"),
            new Book("The Catcher in the Rye",   "J.D. Salinger",       279.75, "Classic")
    );

    // ──────────────────────────────────────────────────────────────────────────
    // Task 2: GET /welcome → returns a welcome message (String)
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System! "
             + "Explore thousands of books at your fingertips.";
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 3: GET /count → returns total number of books (int)
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/count")
    public int getTotalBooks() {
        return BOOK_CATALOG.size();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 4: GET /price → returns sample book price (double)
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/price")
    public double getSamplePrice() {
        return 299.99;  // Sample price of the first book
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 5: GET /books → returns list of all book titles
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/books")
    public List<String> getAllBookTitles() {
        return SAMPLE_TITLES;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 6: GET /books/{id} → returns book details using @PathVariable
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        if (id < 1 || id > BOOK_CATALOG.size()) {
            return "Error: Book with ID " + id + " not found. "
                 + "Valid IDs are 1 to " + BOOK_CATALOG.size() + ".";
        }
        Book book = BOOK_CATALOG.get(id - 1);
        return "Book Details → "
             + "ID: "     + id             + " | "
             + "Title: "  + book.getTitle()  + " | "
             + "Author: " + book.getAuthor() + " | "
             + "Price: ₹" + book.getPrice()  + " | "
             + "Genre: "  + book.getGenre();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 7: GET /search?title=... → accepts a request param and returns message
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        boolean found = SAMPLE_TITLES.stream()
                .anyMatch(t -> t.equalsIgnoreCase(title));
        if (found) {
            return "Search Result: \"" + title + "\" was found in our library catalog!";
        }
        return "Search Result: \"" + title + "\" was not found. "
             + "Try browsing /books for available titles.";
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 8: GET /author/{name} → returns formatted message with author's name
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/author/{name}")
    public String getAuthorInfo(@PathVariable String name) {
        return "Author Profile: " + name
             + " is a celebrated author in our library system. "
             + "Browse their collection using the /search endpoint!";
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 9: POST /addbook → accepts a Book JSON body and adds to in-memory list
    // ──────────────────────────────────────────────────────────────────────────
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully! "
             + "Title: \""  + book.getTitle()  + "\" | "
             + "Author: \"" + book.getAuthor() + "\" | "
             + "Price: ₹"   + book.getPrice()  + " | "
             + "Genre: \""  + book.getGenre()  + "\". "
             + "Total books in your list: " + bookList.size();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Task 10: GET /viewbooks → returns all Book objects added via /addbook
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/viewbooks")
    public List<Book> viewAllBooks() {
        return bookList;
    }
}
