package com.bank.strategy;

import com.bank.model.Transaction;

/**
 * Observer pattern interface to receive transaction updates.
 */
public interface TransactionObserver {
    void onTransactionProcessed(Transaction transaction, String accountId);
}
