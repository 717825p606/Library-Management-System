package com.library.controller;

import com.library.model.book;
import com.library.service.bookservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class addbookcontroller {

    @Autowired
    private bookservice service;

    @GetMapping("/add")
    public String showForm() {
        return "add_book";
    }

    @PostMapping("/addBook")
    public String addBook(@ModelAttribute book b) {
        service.addBook(b);
        return "redirect:/view";
    }
}