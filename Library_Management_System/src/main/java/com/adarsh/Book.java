package com.adarsh;

public class Book {

        private String title;
        private String auther;
        private int isbn;
        private boolean isAvailability;

        public Book(String title, String auther,  int isbn){
            this.title = title;
            this.auther = auther;
            this.isbn = isbn;
            this.isAvailability = true; // by default book is available
        }

        public boolean checkAvailability(){
            return isAvailability;
        }

        public void updateAvailability(boolean status){
            this.isAvailability = status;
        }
        public String getTitle(){
            return title;
        }
}
