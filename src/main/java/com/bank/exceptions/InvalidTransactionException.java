package com.bank.exceptions;

/**
 * Thrown when a transaction is invalid (e.g. negative deposit amount).
 */
public class InvalidTransactionException extends BankingException {
    public InvalidTransactionException(String message) {
        super(message);
    }
}
