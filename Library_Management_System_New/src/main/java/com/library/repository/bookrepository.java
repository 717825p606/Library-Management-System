package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.library.model.book;
import java.util.List;

public interface bookrepository extends JpaRepository<book, Integer> {

    List<book> findByTitleContaining(String title);
    List<book> findByAuthorContaining(String author);
}