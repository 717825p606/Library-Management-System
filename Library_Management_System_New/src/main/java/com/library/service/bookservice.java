package com.library.service;

import com.library.model.book;
import java.util.List;

public interface bookservice {

    book addBook(book b);
    List<book> getAllBooks();
    book getBookById(int id);
    book updateBook(book b);
    void deleteBook(int id);

    List<book> searchByTitle(String title);
    List<book> searchByAuthor(String author);
}