package com.smartbank.models;

public abstract class Account {
    String accountNumber;
    String customerName;
    double balance;

    public abstract double calculateMonthlyInterest();

    public Account(){}
    public Account(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account Number : " + accountNumber + " | Customer Name : " + customerName +" | Account Balance : " + balance ;
    }

    public void printAccountDetails(){
        System.out.println("Account Number : " + this.accountNumber + " | Customer Name : " + this.customerName +" | Account Balance : " + this.balance);
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

}
