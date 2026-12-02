package com.example.exception;

import lombok.Getter;

@Getter
public class UserBusinessException extends Exception {

    private int status;
    private String message;

    public UserBusinessException(){}

    public UserBusinessException(UserTypeExceptionEnum userTypeExceptionEnum) {
        int status = userTypeExceptionEnum.getStatus();
        String message = userTypeExceptionEnum.getMessage();
        this.status = status;
        this.message = message;
    }

}
