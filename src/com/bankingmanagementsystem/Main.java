package com.bankingmanagementsystem;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account[] accounts = new Account[5];
        int accountCount = 0;

        while (true) {
            System.out.println("\n--- Bank Account Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                //CREATE ACCOUNT
                case 1:
                    if (accountCount >= accounts.length) {
                        System.out.println("Maximum account limit reached!");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    int phonenumber;
                    int accNum;
                    String accmail;

                    try {
                        System.out.print("Enter customer phone number: ");
                        phonenumber = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter customer emailID: ");
                        accmail = sc.nextLine();

                        while (true) {
                            System.out.print("Enter new account number: ");
                            accNum = sc.nextInt();


                            if (findAccount(accounts, accNum, accountCount) != null) {
                                System.out.println("This account number already exists! Try another.");
                            } else {
                                break;
                            }
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Please enter numbers only.");
                        sc.nextLine();
                        break;
                    }

                    Customer customer = new Customer(name, phonenumber, accmail);
                    Account newAccount = new Account(accNum, customer);
                    accounts[accountCount] = newAccount;
                    accountCount++;

                    System.out.println("Account created successfully for " + name);
                    break;

                //DEPOSIT
                case 2:
                    if (accountCount == 0) {
                        System.out.println("No accounts available. Please create one first.");
                        break;
                    }

                    try {
                        System.out.print("Enter account number: ");
                        int depAcc = sc.nextInt();
                        Account depAccount = findAccount(accounts, depAcc, accountCount);

                        if (depAccount == null) {
                            System.out.print("Enter amount to deposit: ");
                            double dep = sc.nextDouble();
                            depAccount.deposit(dep);
                        } else {
                            System.out.println("Account not found!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid numbers only.");
                        sc.nextLine();
                    }
                    break;

                //WITHDRAW
                case 3:
                    if (accountCount == 0) {
                        System.out.println("No accounts available. Please create one first.");
                        break;
                    }

                    try {
                        System.out.print("Enter account number: ");
                        int wAcc = sc.nextInt();
                        Account wAccount = findAccount(accounts, wAcc, accountCount);

                        if (wAccount != null) {
                            System.out.print("Enter amount to withdraw: ");
                            double wd = sc.nextDouble();
                            wAccount.withdraw(wd);
                        } else {
                            System.out.println("Account not found!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid numbers only.");
                        sc.nextLine();
                    }
                    break;

                //CHECK BALANCE
                case 4:
                    if (accountCount == 0) {
                        System.out.println("No accounts available. Please create one first.");
                        break;
                    }

                    try {
                        System.out.print("Enter account number: ");
                        int cAcc = sc.nextInt();
                        Account cAccount = findAccount(accounts, cAcc, accountCount);

                        if (cAccount != null) {
                            System.out.println("Customer: " + cAccount.getCustomer().getName());
                            cAccount.checkBalance();
                        } else {
                            System.out.println("Account not found!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid numbers only.");
                        sc.nextLine();
                    }
                    break;

                //TRANSFER
                case 5:
                    if (accountCount < 2) {
                        System.out.println("At least 2 accounts required for transfer.");
                        break;
                    }

                    try {
                        System.out.print("Enter your account number: ");
                        int fromAccNum = sc.nextInt();
                        Account fromAcc = findAccount(accounts, fromAccNum, accountCount);

                        System.out.print("Enter receiver account number: ");
                        int toAccNum = sc.nextInt();
                        Account toAcc = findAccount(accounts, toAccNum, accountCount);

                        if (fromAcc != null && toAcc != null) {
                            System.out.print("Enter amount to transfer: ");
                            double tr = sc.nextDouble();
                            fromAcc.transfer(toAcc, tr);
                        } else {
                            System.out.println("One or both accounts not found!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid numbers only.");
                        sc.nextLine();
                    }
                    break;

                //EXIT
                case 6:
                    System.out.println("Thank you for using the Bank System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    //function to find account by number
    private static Account findAccount(Account[] accounts, int accountNumber, int count) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }
        return null;
    }
}
