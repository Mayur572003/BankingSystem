package com.bank.model;

import com.bank.enums.TransactionType;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents a single transaction on an account.
 * Uses Java 8 DateTime API.
 */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private LocalDateTime timestamp;
    private double amount;
    private TransactionType type;
    private String referenceAccountId; // For transfers, the ID of the other account

    public Transaction(double amount, TransactionType type) {
        this(amount, type, null);
    }

    public Transaction(double amount, TransactionType type, String referenceAccountId) {
        this.transactionId = UUID.randomUUID().toString();
        this.timestamp = LocalDateTime.now();
        this.amount = amount;
        this.type = type;
        this.referenceAccountId = referenceAccountId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public String getReferenceAccountId() {
        return referenceAccountId;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + transactionId + '\'' +
                ", amount=" + amount +
                ", type=" + type +
                ", ts=" + timestamp +
                '}';
    }
}
