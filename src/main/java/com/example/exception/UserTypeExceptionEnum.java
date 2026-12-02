package com.example.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum UserTypeExceptionEnum {

    USER_SEARCH_ERROR(4001, "user search error"),
    USER_ADD_ERROR(4002, "user add error"),
    USER_UPDATE_ERROR(4003, "user update error"),
    USER_DELETE_ERROR(4004, "user delete error");

    private final int status;
    private final String message;

}
