package com.bankingmanagementsystem;

public class Transaction {
    private String type;
    private double amount;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    public void showTransaction() {
        System.out.println("Transaction Type: " + type + ", Amount: " + amount);
    }
}
