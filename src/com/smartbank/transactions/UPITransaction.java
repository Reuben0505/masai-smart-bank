package com.smartbank.transactions;

import com.smartbank.utils.Logger;

public class UPITransaction implements TransactionProcessor, Logger {
    private double lastProcessed = 0.0;

    @Override
    public void process(double amount) {
        if (!TransactionProcessor.validate(amount)) {
            logInfo("UPI process failed - invalid amount: " + amount);
            return;
        }
        lastProcessed = amount;
        logInfo("UPI processed amount: " + amount);
        printReceipt();
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= 0) return false;
        if (amount <= lastProcessed) {
            lastProcessed -= amount;
            logInfo("UPI refund succeeded: " + amount);
            return true;
        } else {
            logInfo("UPI refund failed (amount > lastProcessed): " + amount);
            return false;
        }
    }
}
