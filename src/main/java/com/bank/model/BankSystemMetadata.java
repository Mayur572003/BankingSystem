package com.bank.model;

import java.time.LocalDateTime;

/**
 * Singleton Pattern holding system-wide metadata like uptime start.
 */
public class BankSystemMetadata {
    private static BankSystemMetadata instance;
    private final LocalDateTime startTime;
    private long totalTransactionsProcessed;

    private BankSystemMetadata() {
        this.startTime = LocalDateTime.now();
        this.totalTransactionsProcessed = 0;
    }

    public static synchronized BankSystemMetadata getInstance() {
        if (instance == null) {
            instance = new BankSystemMetadata();
        }
        return instance;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public synchronized void incrementTransactions() {
        this.totalTransactionsProcessed++;
    }

    public synchronized long getTotalTransactionsProcessed() {
        return totalTransactionsProcessed;
    }
}
