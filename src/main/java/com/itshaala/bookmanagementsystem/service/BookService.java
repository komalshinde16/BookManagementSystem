package com.itshaala.bookmanagementsystem.service;

import com.itshaala.bookmanagementsystem.dao.BookDao;
import com.itshaala.bookmanagementsystem.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BookService {
    @Autowired
    private BookDao bookDao;

     public List<Book> getAllBooks() {
         return bookDao.findAll();

     }
     public Book getBookById(int id) {
         return bookDao.findById(id).get();
     }
     public void addBook(Book book) {
         bookDao.save(book);
     }
     public void updateBook(Book book) {
         bookDao.save(book);
     }
     public void deleteBookById(int id) {
         bookDao.deleteById(id);
     }

}
