package com.library.service;

import com.library.model.book;
import com.library.repository.bookrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class bookserviceimpl implements bookservice {

    @Autowired
    private bookrepository repo;

    public book addBook(book b) {
        return repo.save(b);
    }

    public List<book> getAllBooks() {
        return repo.findAll();
    }

    public book getBookById(int id) {
        return repo.findById(id).orElse(null);
    }

    public book updateBook(book b) {
        return repo.save(b);
    }

    public void deleteBook(int id) {
        repo.deleteById(id);
    }

    public List<book> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }

    public List<book> searchByAuthor(String author) {
        return repo.findByAuthorContaining(author);
    }
}