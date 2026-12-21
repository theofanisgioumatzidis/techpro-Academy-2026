package com.example;

public class Book {
    private String title;
    private String author;
    private boolean borrowed;
    private final int id;
    static private int maxId = 0;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.borrowed = false;
        this.id = maxId + 1;
        maxId++;
    }

    public int getId() {
        return this.id;
    }
    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public boolean borrowBook() {
        if (borrowed) {
            System.out.println("The book is alredy borrowed.");
            return false;
        } else {
            this.borrowed = true;
            return true;
        }
    }

    public void returnBook() {
        this.borrowed = false;
    }

}
