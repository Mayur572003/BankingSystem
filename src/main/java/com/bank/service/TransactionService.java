package com.bank.service;

import com.bank.enums.TransactionType;
import com.bank.model.Account;
import com.bank.model.BankSystemMetadata;
import com.bank.model.Transaction;
import com.bank.strategy.TransactionObserver;
import java.util.ArrayList;
import java.util.List;

/**
 * Service to handle transactions and notify observers.
 */
public class TransactionService {
    private final List<TransactionObserver> observers = new ArrayList<>();

    public void addObserver(TransactionObserver observer) {
        observers.add(observer);
    }

    public Transaction createAndRecordTransaction(Account account, double amount, TransactionType type,
            String refAccountId) {
        Transaction transaction = new Transaction(amount, type, refAccountId);

        // Add transaction to account
        account.addTransaction(transaction);

        // Update metadata singleton
        BankSystemMetadata.getInstance().incrementTransactions();

        // Notify observers
        notifyObservers(transaction, account.getAccountNumber());
        return transaction;
    }

    private void notifyObservers(Transaction transaction, String accountId) {
        for (TransactionObserver obs : observers) {
            obs.onTransactionProcessed(transaction, accountId);
        }
    }
}
