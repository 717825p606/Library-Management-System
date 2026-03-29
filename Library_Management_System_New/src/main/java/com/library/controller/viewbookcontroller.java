package com.library.controller;

import com.library.service.bookservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class viewbookcontroller {

    @Autowired
    private bookservice service;

    @GetMapping("/view")
    public String viewBooks(Model model) {
        model.addAttribute("books", service.getAllBooks());
        return "view_books";
    }
}