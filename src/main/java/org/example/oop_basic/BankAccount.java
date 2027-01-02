package org.example.oop_basic;

public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
            System.out.println("Initial balance cannot be negative");
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposited amount cannot be negative");

        } else {
            this.balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Deposited must have a positive amount");
        }  else if (amount > this.balance) {
            System.out.println("Deposited amount cannot be greater than balance");

        } else {
            this.balance -= amount;
        }

    }


    public void printBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }

}


