package com.adarsh;

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("Clean Code", "Robert C Martin", 123);
        Member member1 = new Member(101, "Kamana");

        member1.borrowBook(book1);

        member1.borrowBook(book1);

        member1.returnBook(book1);

    }
}