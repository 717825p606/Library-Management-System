package com.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String author;
    private String genre;
    private String status;

    // Getters and Setters
    public int getId() 
    { 
    	return id; 
    }
    public void setId(int id)
    { 
    	this.id = id; 
    }

    public String getTitle()
    { 
    	return title; 
    }
    public void setTitle(String title) 
    { 
    	this.title = title; 
    }

    public String getAuthor()
    { 
    	return author; 
    }
    public void setAuthor(String author)
    { 
    	this.author = author;
    }

    public String getGenre() 
    { 
    	return genre;
    }
    
    public void setGenre(String genre) 
    { 
    	this.genre = genre;
    }

    public String getStatus() 
    { 
    	return status;
    }
    public void setStatus(String status)
    { 
    	this.status = status;
    }
}