package com.scaler.ATM.exceptions;

public class AccountHolderDoestNotHaveSufficientBalance extends RuntimeException {
    public AccountHolderDoestNotHaveSufficientBalance() {
    }

    public AccountHolderDoestNotHaveSufficientBalance(String message) {
        super(message);
    }
}
