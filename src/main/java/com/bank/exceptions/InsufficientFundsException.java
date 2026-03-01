package com.bank.exceptions;

/**
 * Thrown when an account does not have sufficient funds for a withdrawal or
 * transfer.
 */
public class InsufficientFundsException extends BankingException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
