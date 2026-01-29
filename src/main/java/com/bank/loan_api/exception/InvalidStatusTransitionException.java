package com.bank.loan_api.exception;

public class InvalidStatusTransitionException  extends RuntimeException{
    public InvalidStatusTransitionException(String message) {
        super(message);
    }
}
