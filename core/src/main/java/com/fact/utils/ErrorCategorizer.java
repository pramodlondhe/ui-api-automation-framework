package com.fact.utils;

public class ErrorCategorizer {

    public enum ErrorType {
        LOGIN_ERROR,
        TEST_DATA_ERROR,
        CONNECTIVITY_ERROR,
        APPLICATION_ERROR,
        ASSERTION_ERROR,
        UNKNOWN
    }

    public static ErrorType categorizeError(Throwable error) {
        String errorMessage = error.getMessage() != null ? error.getMessage() : "";

        if (errorMessage.contains("login") || errorMessage.contains("authentication")) {
            return ErrorType.LOGIN_ERROR;
        } else if (errorMessage.contains("Test data not found") || errorMessage.contains("Data load error")) {
            return ErrorType.TEST_DATA_ERROR;
        } else if (errorMessage.contains("Connection timed out") || errorMessage.contains("Network unreachable")) {
            return ErrorType.CONNECTIVITY_ERROR;
        } else if (errorMessage.contains("NullPointerException") || errorMessage.contains("IndexOutOfBoundsException")) {
            return ErrorType.APPLICATION_ERROR;
        } else if (errorMessage.contains("Assertion failed") || errorMessage.contains("Expected value")) {
            return ErrorType.ASSERTION_ERROR;
        } else {
            return ErrorType.UNKNOWN;
        }
    }
}
