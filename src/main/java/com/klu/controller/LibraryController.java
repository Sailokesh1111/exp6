package com.klu.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klu.model.Book;

@RestController
public class LibraryController {

    private List<Book> bookList = new ArrayList<>();

    // 2. Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 3. Count
    @GetMapping("/count")
    public int getCount() {
        return 100;
    }

    // 4. Price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 5. Books list
    @GetMapping("/books")
    public List<String> getBooks() {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Spring");
        list.add("Python");
        return list;
    }

    // 6. Book by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }

    // 7. Search using request param
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // 8. Author name
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by: " + name;
    }

    // 9. Add Book (POST)
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 10. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}