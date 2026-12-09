package com.adarsh;

import java.util.Date;

public class Member {

        private int memberId;
        private String memberName;

        public Member(int memberId, String memberName){
            this.memberId = memberId;
            this.memberName = memberName;
        }

        public boolean borrowBook(Book book){
            if(book  != null && book.checkAvailability()){
                book.updateAvailability(false);
                Date dueDate = new Date(System.currentTimeMillis() + 14L * 24 * 60 * 60 * 1000);
                Borrowing borrowing = new Borrowing(book, this, dueDate);
                borrowing.createBorrowingRecord();
                return true;
            }
            System.out.println("Book " + book.getTitle() + " is currently unavailable");
            return false;
        }

        public void returnBook(Book book){
            if(book != null){
                book.updateAvailability(true);
            }
        }

        public String getMemberName(){
            return memberName;
        }

}
