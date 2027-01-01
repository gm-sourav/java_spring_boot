package org.example;

import org.example.oop_basic.Student;

public class Main {
    public static void main(String[] args) {
        Student student = new Student(1, "Sourov", 3.75);
        student.displayInfo();
        student.updateCgpa(3.90);
        student.displayInfo();
    }
}