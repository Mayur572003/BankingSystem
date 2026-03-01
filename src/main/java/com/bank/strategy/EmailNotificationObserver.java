package com.bank.strategy;

import com.bank.model.Transaction;

/**
 * Observer that sends email notifications (Simulated).
 */
public class EmailNotificationObserver implements TransactionObserver {

    @Override
    public void onTransactionProcessed(Transaction transaction, String accountId) {
        // In a real system, this would look up the Customer by accountId and send an
        // email
        System.out.println("Email Notification: Transaction of " + transaction.getAmount()
                + " (" + transaction.getType() + ") occurred on account " + accountId);
    }
}
