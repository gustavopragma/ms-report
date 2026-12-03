package com.onclass.ms_report.domain.exception;

public class TechnicalException extends RuntimeException {
    private final ErrorCode errorCode;

    public TechnicalException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}