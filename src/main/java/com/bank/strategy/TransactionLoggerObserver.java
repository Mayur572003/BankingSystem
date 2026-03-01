package com.bank.strategy;

import com.bank.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Observer that logs transactions as they happen.
 */
public class TransactionLoggerObserver implements TransactionObserver {
    private static final Logger logger = LoggerFactory.getLogger(TransactionLoggerObserver.class);

    @Override
    public void onTransactionProcessed(Transaction transaction, String accountId) {
        logger.info("Transaction Processed on {}: {} {} (ID: {})",
                accountId, transaction.getType(), transaction.getAmount(), transaction.getTransactionId());
    }
}
