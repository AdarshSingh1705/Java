package com.adarsh;

import java.util.Date;

public class Borrowing {

    private Book book;
    private Member member;
    private Date dueDate;

    public Borrowing(Book book, Member member, Date dueDate){
        this.book = book;
        this.member = member;
        this.dueDate = dueDate;
    }

    public void createBorrowingRecord(){
        System.out.println("Book Borrowed is created successfully. ");
        displayBorrowingDetails();
    }

    public void displayBorrowingDetails(){
        System.out.println("Book : " + book.getTitle());
        System.out.println("Borrower Name : " + member.getMemberName());
        System.out.println("Due Date : " + dueDate);
        System.out.println("---------------------------------------------");
    }

}
