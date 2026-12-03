package com.onclass.ms_report.domain.exception;

public enum ErrorCode {
    INTERNAL_SERVER_ERROR("SE001", "Unexpected internal server error", 500),
    VALIDATION_ERROR("SE_002", "Validation error", 400),
    BOOTCAMP_REPORT_NOT_FOUND("SE_003", "Bootcamp not found", 404);

    private final String code;
    private final String message;
    private final int statusCode;

    ErrorCode(String code, String message, int statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public int getStatusCode() {
        return statusCode;
    }
}