package com.smartbank.models;
import com.smartbank.utils.Logger;

public class SavingsAccount extends Account implements Logger {

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        double principal = balance;
        final double rate = 0.075;
        int months = 12;
        double result = (principal * rate) / months;
        System.out.println("Monthly Interest : " + result);
        return result;
    }

    public void applyCashback(String type) {
        if ("standard".equalsIgnoreCase(type)) {
            double cashback = balance * 0.01;
            balance += cashback;
            System.out.println("Standard Cashback Applied : ₹" + cashback);
        }
    }

    public void applyCashback(String type, double percent) {
        if ("custom".equalsIgnoreCase(type)) {
            double cashback = balance * (percent / 100);
            balance += cashback;
            System.out.println("Custom Cashback Applied : ₹" + cashback);
        }
    }
}
