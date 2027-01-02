package org.example.oop_basic;

public class Student {
    public int id;
    public String name;
    public double cgpa;

    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    public void displayInfo(){
        System.out.println("Student id: "+id);
        System.out.println("Student name: "+name);
        System.out.println("Student cgpa: "+cgpa);
    }

    public void updateCgpa(double newCgpa){
       if (newCgpa >= 0.0 && newCgpa <= 4.0) {
           this.cgpa = newCgpa;
       } else {
           System.out.println("CGPA out of range");
       }
    }
}

