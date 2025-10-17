package com.bankingmanagementsystem;

public class Customer {
    private String name;
    private int customerId;
    private String mail;

    public Customer(String name, int customerId, String mail) {
        this.name = name;
        this.customerId = customerId;
        this.mail = mail;
    }

    public String getName() {
        return name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getMail() {
        return mail;
    }

}
