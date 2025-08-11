package com.itshaala.bookmanagementsystem.controller;


import com.itshaala.bookmanagementsystem.model.Book;
import com.itshaala.bookmanagementsystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping(value = "/book")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookService.getBookById(id);

    }
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping
    public void addBook(@RequestBody Book book) {
        bookService.addBook(book);
    }
    @PutMapping
    public void updateBook(@RequestBody Book book) {
        bookService.updateBook(book);
    }
    @DeleteMapping
    public void deleteBook(@RequestBody Book book) {
        bookService.deleteBookById(book.getId());
    }
}
