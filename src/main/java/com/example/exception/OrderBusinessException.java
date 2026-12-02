package com.example.exception;

import lombok.Getter;

@Getter
public class OrderBusinessException extends Exception {

    private Integer status;
    private String message;

    public OrderBusinessException(){}

    public OrderBusinessException(OrderTypeExceptionEnum orderAddError){
        int status = orderAddError.getStatus();
        String message = orderAddError.getMessage();
        this.status = status;
        this.message = message;
    }

}
