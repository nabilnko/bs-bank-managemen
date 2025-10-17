package com.bankingmanagementsystem;

public class Account {
    private int accountNumber;
    private double balance;
    private Customer customer;

    public Account(int accountNumber, Customer customer) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        }
    }

    public void transfer(Account toAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid transfer amount!");
        } else if (amount > balance) {
            System.out.println("Not enough balance to transfer!");
        } else {
            this.balance -= amount;
            toAccount.balance += amount;
            System.out.println("Transferred " + amount + " to Account " + toAccount.accountNumber);
        }
    }

    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }
}
