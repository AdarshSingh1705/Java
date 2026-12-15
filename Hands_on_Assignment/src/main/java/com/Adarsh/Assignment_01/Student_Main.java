package com.Adarsh.Assignment_01;
//Q1. Write a program to print the names of students by creating a Student class.
// If no name is passed while creating an object of Student class,
// then the name should be "Unknown",
// otherwise the name should be equal to the String value passed while creating object of Student class.

class Student{

    String name;

    Student(){
        name = "Unknown";
    }

    Student(String name){
        this.name = name;
    }

    void display(){
        System.out.println("Student Name: " + name);
    }

}

public class Student_Main{

    public static void main(String[] args){

        Student stud1 = new Student();
        Student stud2 = new Student("Adarsh Singh");

        stud1.display();
        stud2.display();

    }

}
