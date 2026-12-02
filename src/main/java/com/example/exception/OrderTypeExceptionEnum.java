package com.example.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderTypeExceptionEnum {

    ORDER_SEARCH_ERROR(5001, "order search error"),
    ORDER_ADD_ERROR(5002, "order add error"),
    ORDER_UPDATE_ERROR(5003, "order update error"),
    ORDER_DELETE_ERROR(5004, "order delete error");

    private final int status;
    private final String message;

}
