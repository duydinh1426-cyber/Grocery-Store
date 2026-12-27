package com.khanhduy.grocerystore.exception;

import com.khanhduy.grocerystore.util.ErrorCodeUtil;

import lombok.Getter;

@Getter
public class ErrorCodeException extends RuntimeException {
    
    private final ErrorCodeUtil errorCode;

    public ErrorCodeException(ErrorCodeUtil errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode.getCode();
    }
}