package org.example.exception;

import lombok.Getter;

@Getter
public class AuthException extends RuntimeException{
    private ErrorType errorType;

    public AuthException(ErrorType errorType){
        super(errorType.getMessage());
        this.errorType = errorType;
    }
}
