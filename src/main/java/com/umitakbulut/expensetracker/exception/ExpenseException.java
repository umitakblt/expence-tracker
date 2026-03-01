package com.umitakbulut.expensetracker.exception;

public class ExpenseException extends RuntimeException {

    private final String errorCode;

    public ExpenseException(String message) {
        super(message);
        this.errorCode = "INTERNAL_ERROR";
    }

    public ExpenseException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
