package com.example;

public class LibraryMember {
    private String name;
    private String memberId;
    private Book borrowedBook;


    public LibraryMember(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() {
        return this.name;
    }

    public String getMemberId() {
        return this.memberId;
    }

    public Book getBorrowedBook() {
        return this.borrowedBook;
    }

    public void borrow(Book book) {
        if (this.borrowedBook != null) {
            System.out.println("The user has borrowed a book already.");
            return;
        }
        if (book.borrowBook()) {
            this.borrowedBook = book;
        }
    }

    public void returnBook() {
        if (borrowedBook == null) {
            System.out.println("The member has not a book borrowed.");
            return;
        }
        this.borrowedBook.returnBook();
        this.borrowedBook = null;
    }

    public void displayInfo() {
        System.out.println("Member's name: " + this.name);
        System.out.println("Member's ID: " + this.memberId);
        if (this.borrowedBook == null) {
            System.out.println("The member has not a book borrowed.");
        } else {
            System.out.println("Member's borrowed book title: " + this.borrowedBook.getTitle());
        }
    }
    
}
