package com.example.CreditCardService.exception;

public class LimitExceededException extends RuntimeException {

    public LimitExceededException() {
        super();
    }

    public LimitExceededException(String message) {
        super(message);
    }
}
