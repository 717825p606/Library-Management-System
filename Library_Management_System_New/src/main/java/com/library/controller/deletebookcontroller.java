package com.library.controller;

import com.library.service.bookservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class deletebookcontroller {

    @Autowired
    private bookservice service;

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "redirect:/view";
    }
}