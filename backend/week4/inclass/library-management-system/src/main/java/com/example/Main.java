package com.example;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("The Hobbit", "J.R.R. Tolkien");
        Book book2 = new Book("1984", "George Orwell");

        LibraryMember john = new LibraryMember("John", "001");
        LibraryMember maria = new LibraryMember("Maria", "002");
    
        john.borrow(book1);
        maria.borrow(book1);
        john.borrow(book2);


        john.returnBook();
        maria.borrow(book1);

        john.returnBook();

        john.displayInfo();
        maria.displayInfo();
        System.out.println("The id of book1 is: " + book1.getId());
        System.out.println("The id of book2 is: " + book2.getId());
    }
}