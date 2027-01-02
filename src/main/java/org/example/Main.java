package org.example;

import org.example.oop_basic.BankAccount;
import org.example.oop_basic.Student;

public class Main {
    public static void main(String[] args) {
//        Student student = new Student(1, "Sourov", 3.75);
//        student.displayInfo();
//        student.updateCgpa(3.90);
//        student.displayInfo();

        BankAccount bankAccount = new BankAccount("12", "Sourov",1000.0);
//        bankAccount.deposit(500.0);
//        bankAccount.printBalance();
//        bankAccount.withdraw(300.0);
//        bankAccount.printBalance();

        bankAccount.withdraw(2000);
        bankAccount.printBalance();



    }
}