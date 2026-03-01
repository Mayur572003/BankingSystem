package com.bank.exceptions;

/**
 * Thrown when an account cannot be found by its identifier.
 */
public class AccountNotFoundException extends BankingException {
    public AccountNotFoundException(String message) {
        super(message);
    }
}
