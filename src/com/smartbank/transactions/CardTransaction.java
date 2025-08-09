package com.smartbank.transactions;

import com.smartbank.utils.Logger;

public class CardTransaction implements TransactionProcessor, Logger {
    private double lastProcessed = 0.0;
    private boolean settled = false;

    @Override
    public void process(double amount) {
        if (!TransactionProcessor.validate(amount)) {
            logInfo("Card process failed - invalid amount: " + amount);
            return;
        }
        lastProcessed = amount;
        settled = true;
        logInfo("Card transaction processed and settled for: " + amount);
        printReceipt();
    }

    @Override
    public boolean refund(double amount) {
        if (!settled || amount <= 0) {
            logInfo("Card refund failed - not settled or invalid amount: " + amount);
            return false;
        }
        if (amount <= lastProcessed) {
            lastProcessed -= amount;
            logInfo("Card refund succeeded: " + amount);
            return true;
        } else {
            logInfo("Card refund failed (amount > lastProcessed): " + amount);
            return false;
        }
    }
}
