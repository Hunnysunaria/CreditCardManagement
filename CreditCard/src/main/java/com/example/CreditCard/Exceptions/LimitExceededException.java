package com.example.CreditCard.Exceptions;



public class LimitExceededException extends RuntimeException {
    public LimitExceededException(String message) {
        super(message);
    }
}

