package com.library.controller;

import com.library.model.book;
import com.library.service.bookservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class updatebookcontroller {

    @Autowired
    private bookservice service;

    @GetMapping("/edit/{id}")
    public String editBook(@PathVariable int id, Model model) {
        model.addAttribute("book", service.getBookById(id));
        return "update_book";
    }

    @PostMapping("/update")
    public String updateBook(@ModelAttribute book b) {
        service.updateBook(b);
        return "redirect:/view";
    }
}